
public List<Department> getDepartmentTree(Long parentId) {
    // 查询所有部门
    List<Department> allDepartments = departmentRepository.findAll();

    // 将部门按父ID分组
    Map<Long, List<Department>> departmentMap = allDepartments.stream()
        .filter(dept -> dept.getParentId() != null)  // 过滤掉parentId为null的部门
        .collect(Collectors.groupingBy(Department::getParentId));

    // 构建树形结构
    return buildTree(departmentMap, parentId);
}

private List<Department> buildTree(Map<Long, List<Department>> departmentMap, Long parentId) {
    List<Department> tree = new ArrayList<>();
    List<Department> departments = departmentMap.getOrDefault(parentId, Collections.emptyList());
    for (Department dept : departments) {
        dept.setChildren(buildTree(departmentMap, dept.getId()));
        tree.add(dept);
    }
    return tree;
}
