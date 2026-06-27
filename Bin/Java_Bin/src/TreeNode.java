import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class TreeNode{
    private Node rootNode;
    private int lenTree;

    public TreeNode(){
        rootNode = null;
    }

    public Node findNodeByValue(long id, long subId){
            if (rootNode == null) {
                return rootNode;
            }

            Node currentNode = rootNode;
            Node newNode = new Node(id, subId, currentNode.getClassName());
            while (currentNode.compareTo(newNode) != 0) {
                if (currentNode.compareTo(newNode) > 0) {
                    currentNode = currentNode.getLeftNode();
                } else {
                    currentNode = currentNode.getRightNode();
                }

                if (currentNode == null) {
                    return null;
                }
            }

            return currentNode;

    }

    public void insertNode(long id, long subId, String className){
        try{
            if(id==0 || subId==0){
                throw new InvalidInputException("Ошибка инициализации узла: введённые параметры id или subId имеют значение null");
            }
            Node newNode = new Node(id, subId, className);
            if(rootNode == null){
                rootNode = newNode;
                lenTree++;
            }
            else{
                Node currentNode = rootNode;
                Node parentNode;
                if(newNode.getClassName() != rootNode.getClassName()){
                    throw new InvalidInputException("Ошибка инициализации узла: введённый className не соответствуют className главного узла");
                }
                while(true){
                    parentNode = currentNode;

                    if(newNode.compareTo(currentNode) == 0){
                        throw new InvalidInputException("Ошибка инициализации узла: введённые id и subId уже существуют");
                    }
                    else if(newNode.compareTo(currentNode) < 0){
                        currentNode = currentNode.getLeftNode();
                        if(currentNode == null){
                            newNode.setParentNode(parentNode);
                            parentNode.setLeftNode(newNode);
                            lenTree++;
                            return;
                        }
                    }
                    else{
                        currentNode = currentNode.getRightNode();
                        if(currentNode==null){
                            newNode.setParentNode(parentNode);
                            parentNode.setRightNode(newNode);
                            lenTree++;
                            return;
                        }
                    }
                }
            }
        }
        catch(InvalidInputException e){
            System.out.println(e);
        }
        finally{
            return;
        }

    }

    public void deleteNode(long id, long subId){
        if(rootNode == null){
            rootNode = null;
        }
        else {
            Node delNode = new Node(id, subId, rootNode.getClassName());
            if(rootNode.compareTo(delNode) == 0){
                Node newNode = rootNode.getRightNode();
                Node newParentNode = newNode;
                while(newNode != null){
                    newParentNode = newNode;
                    newNode = newNode.getLeftNode();
                }
                rootNode.setId(newParentNode.getId());
                rootNode.setSubId(newParentNode.getSubId());
                if(newParentNode.getRightNode() != null) {
                    Node node = newParentNode.getParentNode();
                    node.setRightNode(newParentNode.getRightNode());
                }
                else{
                    newParentNode = null;
                }
            }
            else {
                Node currentNode = rootNode;
                Node parentNode;

                while(currentNode.compareTo(delNode) != 0){
                    parentNode = currentNode;
                    if(delNode.compareTo(currentNode) < 0){
                        currentNode = currentNode.getLeftNode();
                        if(currentNode.compareTo(delNode) == 0){
                            if(currentNode.getLeftNode() == null && currentNode.getRightNode() == null){
                                currentNode = null;
                            }
                            else if(currentNode.getLeftNode() != null && currentNode.getRightNode() == null){
                                parentNode.setLeftNode(currentNode.getLeftNode());
                            }
                            else if(currentNode.getLeftNode() == null && currentNode.getRightNode() != null){
                                parentNode.setLeftNode(currentNode.getRightNode());
                            }
                            else{
                                Node newNode = currentNode.getRightNode();
                                Node newParentNode = newNode;
                                while(newNode != null){
                                    newParentNode = newNode;
                                    newNode = newNode.getLeftNode();
                                }
                                currentNode.setId(newParentNode.getId());
                                currentNode.setSubId(newParentNode.getSubId());
                                if(newParentNode.getRightNode() != null) {
                                    Node node = newParentNode.getParentNode();
                                    node.setRightNode(newParentNode.getRightNode());
                                }
                                else{
                                    newParentNode = null;
                                }
                            }
                        }
                    }
                    else{
                        currentNode = currentNode.getRightNode();
                        if(currentNode.compareTo(delNode) == 0){
                            if(currentNode.getLeftNode() == null && currentNode.getRightNode() == null){
                                currentNode = null;
                            }
                            else if(currentNode.getLeftNode() != null && currentNode.getRightNode() == null){
                                parentNode.setRightNode(currentNode.getLeftNode());
                            }
                            else if(currentNode.getLeftNode() == null && currentNode.getRightNode() != null){
                                parentNode.setRightNode(currentNode.getRightNode());
                            }
                            else{
                                Node newNode = currentNode.getLeftNode();
                                Node newParentNode = newNode;
                                while(newNode != null){
                                    newParentNode = newNode;
                                    newNode = newNode.getRightNode();
                                }
                                currentNode.setId(newParentNode.getId());
                                currentNode.setSubId(newParentNode.getSubId());
                                if(newParentNode.getLeftNode() != null) {
                                    Node node = newParentNode.getParentNode();
                                    node.setLeftNode(newParentNode.getLeftNode());
                                }
                                else{
                                    newParentNode = null;
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    public List<String> getAllNode(){
        List<String> allNode = new ArrayList<>();

        Stack globalStack = new Stack();
        globalStack.push(rootNode);
        int gaps = 32;
        boolean isRowEmpty = false;

        while(isRowEmpty == false){
            isRowEmpty = true;
            Stack localStack = new Stack();


            while(globalStack.isEmpty() == false){
                Node temp = (Node)globalStack.pop();
                if(temp != null){
                    String tempFormated = String.format("%d;%d;%s", temp.getId(), temp.getSubId(), temp.getClassName());
                    allNode.add(tempFormated);
                    localStack.push(temp.getLeftNode());
                    localStack.push(temp.getRightNode());

                    if(temp.getLeftNode() != null || temp.getRightNode() != null){
                        isRowEmpty = false;
                    }
                }
            }

            while (localStack.isEmpty() == false) {
                globalStack.push(localStack.pop());
            }


        }
        return allNode;

    }


}
