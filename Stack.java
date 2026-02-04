public class Stack {
    int maxSize;
    char[] chars;
    int pointer=-1;

    public Stack(int maxSize, char[] chars, int pointer) {
        this.maxSize = maxSize;
        this.chars = chars;
        this.pointer = pointer;
    }

    public Stack(){

    }

    public void push(char letter){
        chars[pointer+1] = letter;
        pointer += 1;

    }
    public char pop(char popped){
        popped = chars[pointer];
        pointer -=1;
        return popped;
    }
    public char peek(){
        char peeked;
        peeked = chars[pointer];
        return peeked;
    }
    public boolean full() {
        if(pointer == maxSize) {
            return true;
        }
        return false;
    }
    public boolean empty() {
        if(pointer == -1) {
            return true;
        }
        return false;
    }
    public void print(){
        for(int i = 0; i< pointer+1; i++){
            System.out.print(chars[i]);
        }
    }
}