public class KeyCodeDoorLock {
    String code;
    boolean lock_state;
    int attempts;
    boolean hard_lock;

    public KeyCodeDoorLock(){
        this.code = "0000";
        this.lock_state = true;
        this.attempts = 0;
        this.hard_lock = false;
    }

    public boolean enter_code(String code){
        if ((code.equals(this.code)) && (lock_state) && (!this.hard_lock)){
            this.lock_state = false;
            this.attempts = 0;
            return true;
        }
        else{
            this.attempts += 1;
            this.lock_state = true;
            if (this.attempts >= 3){
                this.hard_lock = true;
            }
            return false;
        }

    }

    public boolean is_locked(){
        return this.lock_state;
    }

    public boolean is_hard_locked(){
        return this.hard_lock;
    }

    public boolean reset(String code){
        if (!this.lock_state){
            this.code = code;
            return true;
        }
        else{
            return false;
        }
    }

    public void lock(){
        this.lock_state = true;
    }
}
