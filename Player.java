public class Player {
    private int position;
private boolean finished;

 public Player(String name) {
        this.position = 1;
        this.finished = false;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }
    public int getPosition(){
         return position;
    }
    public void setPosition(int position){
        this.position=position;
    }
}

