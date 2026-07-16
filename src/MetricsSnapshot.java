public class MetricsSnapshot      {
    int id ;
    int projectId;
    String scanTimesTamp;
    int totalLines;
    int ClassCount;
    int MethodCount;


    private MetricsSnapshot(int id , int projectId, String scanTimesTamp, int totalLines,int classCount,int MethodCount){
        this.id=id;
        this.projectId=projectId;



        this.scanTimesTamp=scanTimesTamp;
        this.totalLines=totalLines;
        this.MethodCount=MethodCount;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public int getProjectId(){
        return projectId;
    }
    public void setProjectId(int projectId){
                this.projectId=projectId;
    }
    public String getScanTimesTamp(){
        return scanTimesTamp;
    }
        public void setScanTimesTamp(String scanTimesTamp){
        this.scanTimesTamp=scanTimesTamp;
    }
    public int getTotalLines(){
        return totalLines;
    }
    public void setTotalLines(int totalLines){
        this.totalLines=totalLines;
    }
    public int getClassCount(){
        return ClassCount;
    }
    public void setClassCount(int ClassCount){
        this.ClassCount=ClassCount;
    }
    public int getMethodCount(){
        return MethodCount;
    }
    public void setMethodCount(int MethodCount){
        this.MethodCount=MethodCount;
    }
}