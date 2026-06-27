class Node implements Comparable<Node> {
    private long id;
    private long subId;
    private String className;
    private Node parentNode;
    private Node leftNode;
    private Node rightNode;

    public Node(long id, long subId, String className){
        this.id = id;
        this.subId = subId;
        this.className = className;
    }

    public Node(){
        this.id = 0;
        this.subId = 0;
        this.className = null;
    }

    public void setId(long id){
        this.id = id;
    }

    public void setSubId(long subId){
        this.subId = subId;
    }


    public void printId(){
        System.out.println("Id узла: " + id);
    }

    public long getId(){
        return this.id;
    }



    public void printSubId(){
        System.out.println("subId узла: " + subId);
    }

    public long getSubId(){
        return this.subId;
    }



    public void printClassName(){
        System.out.println("ClassName узла: " + className);
    }

    public String getClassName(){
        return this.className;
    }



    public void printParentNode(){
        System.out.println("ParentNode узла: " + parentNode);
    }

    public Node getParentNode(){
        return this.parentNode;
    }

    public void setParentNode(Node newParentNode){
        this.parentNode = newParentNode;
    }



    public void printLeftNode(){
        System.out.println("LeftNode узла: " + leftNode);
    }

    public Node getLeftNode(){
        return this.leftNode;
    }

    public void setLeftNode(Node newLeftNode){
        this.leftNode = newLeftNode;
    }



    public void printRightNode(){
        System.out.println("RightNode узла: " + rightNode);
    }

    public Node getRightNode(){
        return this.rightNode;
    }

    public void setRightNode(Node newRightNode){
        this.rightNode = newRightNode;
    }

    @Override
    public String toString(){
        return "{\n" +
                "'id': " + id + "\n" +
                "'subId': " + subId + "\n" +
                "'className': " + className + "\n" +
                "'parentNode': " + parentNode + "\n" +
                "'leftNode': " + leftNode + "\n" +
                "'rightNode': " + rightNode + "\n" +
                "}\n";
    }

    @Override
    public int compareTo(Node other){
        if(id < other.id){
            return -1;
        }
        else if(id > other.id){
            return 1;
        }
        else{
            if(subId < other.subId){
                return -1;
            }
            else if(subId > other.subId){
                return 1;
            }
        }
        return 0;
    }
}














