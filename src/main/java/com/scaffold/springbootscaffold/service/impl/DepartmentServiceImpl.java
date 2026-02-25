package com.scaffold.springbootscaffold.service.impl;

import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.lang.tree.TreeNodeConfig;
import cn.hutool.core.lang.tree.TreeUtil;
import com.scaffold.springbootscaffold.entity.Department;
import com.scaffold.springbootscaffold.mapper.DepartmentMapper;
import com.scaffold.springbootscaffold.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> getAllDepartments() {
        return buildDepartmentTree(departmentMapper.findAllByParentId(null));
    }

    @Override
    public List<Tree<String>> selectByHutool(Integer id) {
        return null;
    }


    /**
     * 根据id 查询构建部门树，思路是每次都查询出所有，然后在代码里进行递归构建，最后返回对应id的对象，此时对象里面已经包含了树形结构
     *
     * @param id
     * @return
     */
    @Override
    public List<Department> getDepartmentTree(Integer id) {
        // 1. 查询所有部门数据
        List<Department> allDepartments = departmentMapper.findAll();

        // 2. 构建完整部门树
        List<Department> departmentTree = buildDepartmentTree(allDepartments);
        
        // 3. 如果id为空返回完整树，否则返回指定节点的子树
        if (id == null) {
            return departmentTree;
        } else {
            // 查找匹配的部门节点
            List<Department> result = new ArrayList<>();
            for (Department dept : departmentTree) {
                Department matched = findDepartmentById(dept, id);
                if (matched != null) {
                    result.add(matched);
                    break;
                }
            }
            return result;
        }
    }

    /**
     * 在树形结构中查找指定ID的部门
     * @param department 树形结构的部门
     * @param id 要查找的ID
     * @return 找到的部门
     */
    private Department findDepartmentById(Department department, Integer id) {
        if (department.getId().equals(id)) {
            return department;
        }
        
        if (department.getChildren() != null) {
            for (Department child : department.getChildren()) {
                Department found = findDepartmentById(child, id);
                if (found != null) {
                    return found;
                }
            }
        }
        
        return null;
    }

    @Override
    public Department getDepartmentById(Integer id) {
        Department department = departmentMapper.selectById(id);
        if (department != null) {
            department.setChildren(buildDepartmentTree(departmentMapper.findAllByParentId(id.longValue())));
        }
        return department;
    }

    /**
     * 如果成功返回true ，否则返回false
     * @return
     */
    @Override
    public Boolean generateTestData() {
        int id = 0;

        // 创建根节点
        Department root = new Department();
        root.setId(id);
        root.setName("根部门");
        root.setCoordinates("120.12345,30.12345");
        root.setProvinceCityArea("浙江省杭州市西湖区");
        root.setIntroduction("这是一个测试部门");
        root.setImageUrls("[\"http://example.com/image1.jpg\"]");
        departmentMapper.insert(root);

        // 递归生成子节点
        // 生成深度6 ，节点数量4 的子部门

        generateSubDepartments(id, 1, 0);
        return true;
    }

    /**
     *   递归生成当前部门的子部门
     *   深度为6 ，节点数量为4
     *   0  // 1
     *   1 2 3 //3
     *   4 5 6 7 8 9 10 11 12  // 9
     *   13        // 27
     * @param parentId
     * @param depth
     */
    private void generateSubDepartments(Integer id, Integer depth ,Integer childId ) {
        if (depth == 6 ) {
            return;
        }
        int childNumber = 4;
        int totalDepartments = (int) Math.pow(childNumber, depth);
        for (int i = 1; i <= totalDepartments ; i++) {
            Department department = new Department();
            childId = childId + 1;
            department.setId(childId); // 确保每次递增
            // 当前子节点满了则 pid +1
            if (i != 1 && i % childNumber == 1) {
                id++;
            }
            department.setParentId(id);
            department.setName("部门" + department.getId() +"--"+ department.getParentId());
            department.setCoordinates("120.12345,30.12345");
            department.setProvinceCityArea("浙江省杭州市西湖区");
            department.setImageUrls("[\"http://example.com/image1.jpg\"]");
            departmentMapper.insert(department);
        }
        // 说明进入下一层
        // 进入下一层要从左往右生成 ，所有 id 都要减去当前层节点的数量
        generateSubDepartments(childId - totalDepartments + 1, depth + 1, childId);
    }

    @Override
    public void deleteAll() {
        departmentMapper.deleteAll();
    }



    /**
     * 构建部门树 , Map的方式 时间复杂度On
     * @param departments
     * @return
     */
    private List<Department> buildDepartmentTree(List<Department> departments) {
        List<Department> rootDepartments = new ArrayList<>();
        Map<String,String> mapIdToPid = new HashMap();
        for (Department department : departments) {
            if (department.getParentId() == null) {
                // 根部门 没有父部门 直接放入
                rootDepartments.add(department);
            }else {
                mapIdToPid.put(department.getId().toString(), department.getParentId().toString());
            }

            }
        for (Department department : departments) {
                //  找到当前部门的 父部门
                String parentId = mapIdToPid.get(department.getId().toString());
                for (Department parent : departments) {
                    if (parent.getId().toString().equals(parentId)) {
                        parent.getChildren().add(department);
                        break;
                    }
                }

        }
        return rootDepartments;
    }





    /**
     * 构建部门树 , 双层for递归的形式 时间复杂度On 平方
     * @param departments
     * @return
     */
//    private List<Department> buildDepartmentTree(List<Department> departments) {
//        List<Department> rootDepartments = new ArrayList<>();
//        for (Department department : departments) {
//            if (department.getParentId() == null) {
//                // 根部门 没有父部门 直接放入
//                // 这里一开始这里是没有子节点的
//                rootDepartments.add(department);
//            } else {
//                //  找到当前部门的 父部门
//                for (Department parent : departments) {
//                    // 寻找当前部门的父部门
//                    if (department.getParentId().equals(parent.getId())) {
//                        if (parent.getChildren() == null) {
//                            parent.setChildren(new ArrayList<>());
//                        }
//                        //  将当前部门添加到父部门下
//                        //  理解这一步很关键，为什么这一步能改变rootDepartments里的对象呢，仔细观察，rootDepartments 里add进了根节点department
//                        //  而这里的parent 就是根节点，将当前部门添加到根节点的子节点里，其实是改变了根节点department的children属性
//                        parent.getChildren().add(department);
//                        // 既然已经找到了父部门，就不需要再继续遍历了，因为只有一个父部门
//                        break;
//                    }
//                }
//            }
//        }
//        return rootDepartments;
//    }
}