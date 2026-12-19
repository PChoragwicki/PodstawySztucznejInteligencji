void main() {
    List<HashMap<String,Float>> parentList = new ArrayList<>();
    List<HashMap<String,Float>> childList = new ArrayList<>();
    List<HashMap<String,Float>> tempList = new ArrayList<>();
    int parentSize = 100;
    int lengthOfCycle = 100000;
    for(int i=0;i<parentSize;i++){
        HashMap<String,Float> object = new HashMap<>();
        object.put("x",getValueInRange());
        object.put("y",getValueInRange());
        parentList.add(object);
    }
    IO.println("Starting list: ");
    IO.println(parentList);
    for(int i=0;i<lengthOfCycle;i++){
        List<HashMap<String, Float>> shuffled = new ArrayList<>(parentList);
        Collections.shuffle(shuffled);
        for(int j=0;j<parentSize;j+=2){
            HashMap<String,Float> firstObj = shuffled.get(j);
            HashMap<String,Float> secondObj = shuffled.get(j+1);

            HashMap<String,Float> firstChild = new HashMap<>();
            firstChild.put("x",firstObj.get("x"));
            firstChild.put("y",(firstObj.get("y")+secondObj.get("y"))/2);

            HashMap<String,Float> secondChild = new HashMap<>();
            secondChild.put("x",(firstObj.get("x")+secondObj.get("x"))/2);
            secondChild.put("y",secondObj.get("y"));

            String param = ((int) (Math.random() * 2))==0?"x":"y";
            float valueToAppend = (float) (((int) (Math.random() * 2))==0?-0.001:0.001);
            float value;
            if(((int) (Math.random() * 2))==0){
                value = firstChild.get(param) + valueToAppend;
                if(isInRange(value)){
                    firstChild.put(param,value);
                }
            }else{
                value = secondChild.get(param) + valueToAppend;
                if(isInRange(value)){
                    secondChild.put(param,value);
                }
            }

            childList.add(firstChild);
            childList.add(secondChild);
        }
        shuffled = new ArrayList<>(parentList);
        shuffled.addAll(childList);
        Collections.shuffle(shuffled);
        childList = new ArrayList<>();
        //Selekcja
        tempList = new ArrayList<>();
        for(int j=0;j<parentSize*2;j+=2){
            HashMap<String,Float> firstObj = shuffled.get(j);
            HashMap<String,Float> secondObj = shuffled.get(j+1);
            if(getFunctionValue(firstObj)>getFunctionValue(secondObj)){
                tempList.add(firstObj);
            }else{
                tempList.add(secondObj);
            }
        }
        parentList = new ArrayList<>();
        parentList = tempList;
    }
    IO.println("Final list: ");
    IO.println(parentList);

}

public static float getValueInRange(){
    return (float) (Math.random() * 2.0 * Math.PI);
}

public static boolean isInRange(float value) {
    return value >= 0.0f && value <= (float) (2 * Math.PI);
}

public static float getFunctionValue(HashMap<String,Float> values){
    float x = values.get("x");
    float y = values.get("y");
    return (float) (Math.abs(
                Math.sin(x) +
                Math.sin(2 * x) +
                Math.sin(4 * x) +
                Math.sin(8 * x)
        ) + Math.abs(
                Math.cos(y) +
                Math.cos(2 * y) +
                Math.cos(4 * y) +
                Math.cos(8 * y)
        ));
}