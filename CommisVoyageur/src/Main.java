void main() {
    HashMap<Integer,Float> row = new HashMap<>();
    HashMap<Integer, HashMap<Integer, Float>> data = new HashMap<>();
    String filePath = "data.csv";
    int numberOfCities = 100;
    int[] parent = new int[numberOfCities];
    int[] child;
    int cellToModify;
    int cellToModifyWith;
    float parentMaxDistance;
    int failedReproductionCount = 0;
    int bestIteration = 1;
    int failedCountLimit = 100000;
    int currentIteration = 1;
    Random r = new Random();
    try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
        String line;
        br.readLine();
        while ((line = br.readLine()) != null) {
            row = new HashMap<>();
            String[] values = line.split(",");
            int index = Integer.parseInt(values[0]);
            for(int i = 0;i < numberOfCities; i++){
                row.put(i, Float.parseFloat(values[i + 1]));
            }
            data.put(index,row);
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    for(int i=0;i<numberOfCities;i++){
        parent[i] = i;
    }
    IO.println(Arrays.toString(parent));
    parentMaxDistance = calculateDistance(parent,data);
    IO.println("Starting distance: " + parentMaxDistance);
    while(failedReproductionCount<failedCountLimit){
        currentIteration += 1;
        child = parent.clone();
        cellToModify = r.nextInt(numberOfCities);
        cellToModifyWith = cellToModify + 1;
        if(cellToModifyWith == 100){
            cellToModifyWith = 0;
        }
        int oldCellValue = child[cellToModify];
        int newCellValue = child[cellToModifyWith];
        child[cellToModify] = newCellValue;
        child[cellToModifyWith] = oldCellValue;
        float childDistance  = calculateDistance(child,data);
        if(childDistance<parentMaxDistance){
            parent = child;
            parentMaxDistance = childDistance;
            failedReproductionCount = 0;
            bestIteration += currentIteration;
        }else{
            failedReproductionCount+=1;
        }
    }
    IO.println("Ending route:");
    IO.println(Arrays.toString(parent));
    IO.println("Ending distance: " + parentMaxDistance);
    IO.println("Best iteration: " + bestIteration);
}

public float calculateDistance(int[] object, HashMap<Integer, HashMap<Integer, Float>> data){
    float distance = 0.0f;
    for(int i=0;i<99;i++){
        int currentCity = object[i];
        int nextCity = object[i+1];
        distance += data.get(currentCity).get(nextCity);
    }
    return distance;
}