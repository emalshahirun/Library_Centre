package librarycentre_package;

public class Magazine  extends Item{
    private String editor;
    private int issueNum;
    private String pubFreq;
    public static int numOfMag;

    public Magazine(String title, String ISBN) {
        super(title, ISBN);
        numOfMag++;
    }


    public void setIssueNum(int issueNum){
        this.issueNum = issueNum;
    }

    public int getIssueNum(){
        return issueNum;
    }

    public void setPubFreq(String pubFreq){
        this.pubFreq = pubFreq;
    }

    public String getPubFreq(){
        return pubFreq;
    }

    public void setEditor(String editor){
        this.editor = editor;
    }

    public String getEditor(){
        return editor;
    }


    @Override
    public String toString(){
        return super.toString()+ " Issue Number: "+ issueNum + " Publication Frequency: " + pubFreq + "Editor: " + editor;
    }

}

