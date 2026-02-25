import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DepartmentDataGenerator {

    @Autowired
    private DepartmentRepository departmentRepository;

    private static final String[] DEPARTMENT_NAMES = {"总部", "研发部", "市场部", "财务部", "人力资源部", "行政部", "技术支持部", "销售部", "客服部", "采购部"};
    private static final String[] PROVINCES = {"北京", "上海", "广州", "深圳", "杭州", "成都", "武汉", "西安", "南京", "重庆"};
    private static final String[] CITIES = {"朝阳区", "浦东新区", "天河区", "福田区", "西湖区", "锦江区", "江岸区", "雁塔区", "玄武区", "渝中区"};
    private static final String[] AREAS = {"东城区", "徐汇区", "海珠区", "南山区", "上城区", "青羊区", "江汉区", "碑林区", "秦淮区", "大渡口区"};
    private static final String[] INTRODUCTIONS = {"负责公司整体战略规划和执行", "负责产品研发和技术支持", "负责市场推广和品牌建设", "负责财务管理", "负责人力资源管理", "负责行政事务处理", "负责技术支持和问题解决", "负责销售和客户拓展", "负责客户服务和满意度提升", "负责采购和供应链管理"};
    private static final String[] IMAGES = {"image1.jpg", "image2.jpg", "image3.jpg", "image4.jpg", "image5.jpg"};

    public void generateRandomDepartments(int count, int maxLevel) {
        List<Department> departments = new ArrayList<>();
        generateDepartmentsRecursive(null, 1, count, maxLevel, departments);
        departmentRepository.saveAll(departments);
    }

    private void generateDepartmentsRecursive(Long parentId, int currentLevel, int maxCount, int maxLevel, List<Department> departments) {
        if (currentLevel > maxLevel || departments.size() >= maxCount) {
            return;
        }

        Random random = new Random();
        int departmentCount = random.nextInt(5) + 1; // 每层生成1-5个部门

        for (int i = 0; i < departmentCount; i++) {
            Department department = new Department();
            department.setParentId(parentId);
            department.setName(generateDepartmentName(currentLevel, i));
            department.setProvince(PROVINCES[random.nextInt(PROVINCES.length)]);
            department.setCity(CITIES[random.nextInt(CITIES.length)]);
            department.setArea(AREAS[random.nextInt(AREAS.length)]);
            department.setIntroduction(INTRODUCTIONS[random.nextInt(INTRODUCTIONS.length)]);
            department.setImage(IMAGES[random.nextInt(IMAGES.length)]);

            departments.add(department);

            // 递归生成下一级部门
            generateDepartmentsRecursive(department.getId(), currentLevel + 1, maxCount, maxLevel, departments);
        }
    }

    private String generateDepartmentName(int level, int index) {
        StringBuilder name = new StringBuilder();
        for (int i = 0; i < level; i++) {
            name.append("第").append(i + 1).append("级-");
        }
        name.append(DEPARTMENT_NAMES[index % DEPARTMENT_NAMES.length]);
        return name.toString();
    }
}