public class Project  {
    int id ;
    String projectname;
    String rootPath;


    private Project(int id , String projectname, String rootPath){
        this.id=id;
        this.projectname=projectname;
        this.rootPath=rootPath;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public String getProjectname(){
        return projectname;
    }
    public void setProjectname(String projectname){
        this.projectname=projectname;
    }
    public String getRootPath(){
        return rootPath;
    }
        public void setRootPath(String rootPath){
            this.projectname=rootPath;
    }
}