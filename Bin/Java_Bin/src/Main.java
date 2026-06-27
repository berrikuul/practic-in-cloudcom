void main() {
    TreeNode studentsTree = new TreeNode();
    List<Node> correctStudentsTree = new ArrayList<>();

    //добавляем нормальные данные
    studentsTree.insertNode(1,2,"students");
    studentsTree.insertNode(1,1,"students");
    studentsTree.insertNode(1,3,"students");

    //проверяем ошибку на не уникальность значений
    studentsTree.insertNode(1,2,"students");

    //отправляем простые id и subId
    studentsTree.insertNode(1,0,"students");
    studentsTree.insertNode(0,4,"students");
    studentsTree.insertNode(0,0,"students");

    //пытаемся вставить узел с другим классом
    studentsTree.insertNode(2,1,"teacher");
    studentsTree.insertNode(3,21,"");
    studentsTree.insertNode(2,4,null);



    correctStudentsTree.add(new Node(1,2,"students"));
    correctStudentsTree.add(new Node(1,1,"students"));
    correctStudentsTree.add(new Node(1,3,"students"));

}