public class Dictionary extends PairMap{
    int count=0;

    public Dictionary(int a){
        keyArray = new String[a];
        valueArray = new String[a];
    }
    public String get(String key){
        for(int i=0;i<count;i++){
            if(key.equals(keyArray[i])){
                return valueArray[i];
            }
        }
        return null;
    }
    public void put(String key, String value){
        for(int i=0; i<count; i++){
            if(key.equals(keyArray[i])){
                valueArray[i]=value;
                return;
            }
        }
        keyArray[count]=key;
        valueArray[count]=value;
        count++;
    }
    public String delete(String key){
        for(int i=0;i<count;i++){
            if(key.equals(keyArray[i])){
                keyArray[i]=null;
                return null;
            }
        }
        return key;
    }
    public int length(){
        return count;
    }

}
