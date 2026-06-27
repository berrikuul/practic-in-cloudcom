import org.junit.Assert;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//В задании сказано, что поля id и subId могут быть пустыми, я немного не разобрался как можно задать значения по умолчанию,
// поэтому в тестах "пустое" поле id и subId будут прописаны "0"

class TreeNodeTestz {

    @Test
    void findNodeByValue() {
        TreeNode studentsTree = new TreeNode();
        List<String> actualStudentsTree = new ArrayList<>();
        List<String> expectedStudentsTree = new ArrayList<>();
        Node findNode = new Node();

        //1. ищем узел в пустом дереве
        findNode = studentsTree.findNodeByValue(1,2);
        if(findNode == null){
            expectedStudentsTree.add("null");
        }
        else {
            try {
                expectedStudentsTree.add(String.format("%d;%d;%s", findNode.getId(), findNode.getSubId(), findNode.getClassName()));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }


        //добавляем нормальные данные
        studentsTree.insertNode(1,2,"students");

        //2. ищем обычный узел в дереве с одним узлом
        findNode = studentsTree.findNodeByValue(1,2);
        if(findNode == null){
            expectedStudentsTree.add("null");
        }
        else {
            try {
                expectedStudentsTree.add(String.format("%d;%d;%s", findNode.getId(), findNode.getSubId(), findNode.getClassName()));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        //3. ищем несуществующий узел в дереве с одним узлом
        findNode = studentsTree.findNodeByValue(1,4);
        if(findNode == null){
            expectedStudentsTree.add("null");
        }
        else {
            try {
                expectedStudentsTree.add(String.format("%d;%d;%s", findNode.getId(), findNode.getSubId(), findNode.getClassName()));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        //добавляем нормальные данные
        studentsTree.insertNode(1,1,"students");
        studentsTree.insertNode(1,3,"students");

        //4. ищем обычный узел
        findNode = studentsTree.findNodeByValue(1,3);
        if(findNode == null){
            expectedStudentsTree.add("null");
        }
        else {
            try {
                expectedStudentsTree.add(String.format("%d;%d;%s", findNode.getId(), findNode.getSubId(), findNode.getClassName()));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        //ищем несуществующий узел
        findNode = studentsTree.findNodeByValue(0,0);
        if(findNode == null){
            expectedStudentsTree.add("null");
        }
        else {
            try {
                expectedStudentsTree.add(String.format("%d;%d;%s", findNode.getId(), findNode.getSubId(), findNode.getClassName()));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }




        actualStudentsTree.add("null");
        actualStudentsTree.add("1;2;students");
        actualStudentsTree.add("null");
        actualStudentsTree.add("1;3;students");
        actualStudentsTree.add("null");


        Assert.assertEquals(expectedStudentsTree, actualStudentsTree);
    }

    @org.junit.jupiter.api.Test
    void insertNode() {
        TreeNode studentsTree = new TreeNode();
        List<String> actualStudentsTree = new ArrayList<>();
        List<String> expectedStudentsTree = new ArrayList<>();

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


        expectedStudentsTree = studentsTree.getAllNode();

        actualStudentsTree.add("1;2;students");
        actualStudentsTree.add("1;1;students");
        actualStudentsTree.add("1;3;students");


        Assert.assertEquals(expectedStudentsTree, actualStudentsTree);


    }

    @org.junit.jupiter.api.Test
    void deleteNode() {
        TreeNode studentsTree = new TreeNode();
        List<String> actualStudentsTree = new ArrayList<>();
        List<String> expectedStudentsTree = new ArrayList<>();

        //пытаемся удалить узел из пустого дерева
        studentsTree.deleteNode(1,1);

        for(long i=1; i<=3; i++){
            for(long j=1; j<=2; j++){
                studentsTree.insertNode(i,j,"student");
            }
        }


        studentsTree.deleteNode(1,1);
        studentsTree.deleteNode(2,2);
        studentsTree.deleteNode(3,1);

        expectedStudentsTree = studentsTree.getAllNode();


        actualStudentsTree.add("1;2;student");
        actualStudentsTree.add("2;1;student");
        actualStudentsTree.add("3;2;student");


        Assert.assertEquals(expectedStudentsTree, actualStudentsTree);
    }
}