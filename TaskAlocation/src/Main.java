void main() {
    List<Float> powerArray = new ArrayList<Float>();
    powerArray.add(1.0f);
    powerArray.add(1.25f);
    powerArray.add(1.5f);
    powerArray.add(1.75f);
    int tasksCount = 100;
    int[] parent = new int[tasksCount];
    int[] child;
    int failedReproductionCount = 0;
    int bestIteration = 1;
    int failedCountLimit = 100000;
    int cellToModify;
    int currentIteration = 1;
    Map<Integer, Float> data = new HashMap<>();
    Random r = new Random();

    String filePath = "data.csv";
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line;
        br.readLine();
        while ((line = br.readLine()) != null) {
            String[] values = line.split(",");
            int index = Integer.parseInt(values[0]);
            float value = Float.parseFloat(values[1]);
            data.put(index, value);
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    for(int i=0;i<tasksCount;i++){
        parent[i] = getRandomProcessor();
    }
    IO.println("Starting table: ");
    IO.println(Arrays.toString(parent));
    float parentMaxTime = findMaxFinishTimeInTable(parent,powerArray,data);
    IO.println("Starting max time: " + parentMaxTime);
    while(failedReproductionCount<failedCountLimit){
        currentIteration += 1;
        child = parent.clone();
        cellToModify = r.nextInt(tasksCount);
        child[cellToModify] = getRandomProcessor(child[cellToModify]);
        float childMaxTime = findMaxFinishTimeInTable(child,powerArray,data);
        if(childMaxTime<parentMaxTime){
            parent = child;
            parentMaxTime = childMaxTime;
            failedReproductionCount = 0;
            bestIteration += currentIteration;
        }else{
            failedReproductionCount+=1;
        }
    }
    IO.println("Ending table: ");
    IO.println(Arrays.toString(parent));
    IO.println("Best iteration: " + bestIteration);
    IO.println("Ending max time: " + parentMaxTime);
    findMaxFinishTimeInTable(parent,powerArray,data,true);
}

public static int getRandomProcessor(){
    return getRandomProcessor(null);
}

public static int getRandomProcessor(Integer excludedNumber) {
    Random random = new Random();
    int number;
    do {
        number = random.nextInt(4) + 1;
    } while (excludedNumber != null && number == excludedNumber);
    return number;
}

public static float findMaxFinishTimeInTable(int[] table,List<Float> powerArray,Map<Integer,Float> data){
    return findMaxFinishTimeInTable(table,powerArray,data,false);
}

public static float findMaxFinishTimeInTable(int[] table,List<Float> powerArray,Map<Integer,Float> data, boolean printWholeMap){
    float max = 0;
    HashMap<Integer,Float> valueMap = new HashMap<>();
    valueMap.put(1,0.0f);
    valueMap.put(2,0.f);
    valueMap.put(3,0.0f);
    valueMap.put(4,0.0f);
    for(int i=0;i<100;i++){
        int index = table[i];
        float value = powerArray.get(index-1) * data.get(i);
        float newVal = valueMap.get(index) + value;
        valueMap.put(index,newVal);
    }
    for(int key:valueMap.keySet()){
        if(max == 0 || max < valueMap.get(key)){
            max = valueMap.get(key);
        }
    }
    if(printWholeMap){
        IO.print("Whole time map: " + valueMap.toString());
    }
    return max;
}