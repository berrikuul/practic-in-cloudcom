import org.json.JSONArray;
import org.json.JSONObject;


void main() {
    String pathToFile = "D:/Study/SummerPracticCloudCom/Tasks/Censor/text.txt";
    String pathSaveFile = "D:/Study/SummerPracticCloudCom/Tasks/Censor/censorText.txt";

    JSONArray listConf = new JSONArray();
    JSONObject conf1 = new JSONObject();
    List<String> regexp = new ArrayList<>();
    regexp.add("редиска");
    regexp.add("сосиска");

    JSONObject conf2 = new JSONObject();

    //{ "type": "Нецензурные выражения", "regexp": [ "^редиска$", "^сосиска$" ], "changeTo": "ДАННЫЕ УДАЛЕНЫ" }
    conf1.put("type", "Нецензурные выражения");
    conf1.put("regexp", regexp);
    conf1.put("changeTo", "ДАННЫЕ УДАЛЕНЫ");

    //{ "type": "Оскорбление", "regexp": [ "^касатик$" ], "changeTo": "ДАННЫЕ УДАЛЕНЫ" }
    conf2.put("type", "Оскорбления");
    regexp.clear();
    regexp.add("касатик");
    conf2.put("regexp", regexp);
    conf2.put("changeTo", "ДАННЫЕ УДАЛЕНЫ");

    listConf.put(conf1);
    listConf.put(conf2);

    Censor(pathToFile, listConf, pathSaveFile, 1);
}



public void Censor(String pathToFile, JSONArray listConf, String pathSaveFile, int operatingMode){
    try{
        Path toFile = Paths.get(pathToFile);
        List<String> lines = Files.readAllLines(toFile);

        if(operatingMode==1){
            String report = "";
            String statistics = "";

            int lenArray = listConf.length();
            for(int i=0; i<lenArray;i++){
                JSONObject conf = listConf.getJSONObject(i);
                String type = (String) conf.get("type");

                JSONArray regexp = (JSONArray) conf.get("regexp");

                String findType = "";
                for(int reg=0; reg<regexp.length(); reg++){
                    Pattern pattern = Pattern.compile((String) regexp.get(reg),Pattern.CASE_INSENSITIVE);
                    //System.out.println(pattern);
                    //Pattern testPattern = Pattern.compile("хочу");
                    int countType = 0;
                    for(int line=0; line<lines.size(); line++) {
                        Matcher matcher = pattern.matcher(lines.get(line));
                        int numLine = line+1;
                        while(matcher.find()){
                            report += "Строка: " + numLine + ", слово: '" + matcher.group(0) + "', причина: '" + type + "', паттерн: '" + regexp.get(reg) + "'\n";
                            countType++;
                        }
                    }
                    if(countType>0){
                        statistics += "Кол-во причин " + "'" + type + "': " + countType + "\n";
                    }
                }
            }

            if(Files.exists(Paths.get(pathSaveFile))){
                Files.delete(Paths.get(pathSaveFile));

            }
            Path saveFile = Files.createFile(Paths.get(pathSaveFile));
            String reportString = "Отчёт: " + "\n" + report + "\n" + "Статистика: " + "\n" + statistics;


            Files.writeString(saveFile, reportString);

        }
        else if(operatingMode==2){
            JSONArray analys = new JSONArray();
            JSONArray results = new JSONArray();

            String analysLine = "";
            String toChangeLine = "";
            for(int line=0; line<lines.size();line++){
                analysLine += lines.get(line) + "\n";
            }

            for(int line=0; line<lines.size(); line++) {
                String replaceLine = "";
                replaceLine = lines.get(line);
                int lenArray = listConf.length();
                for (int i = 0; i < lenArray; i++) {
                    JSONObject conf = listConf.getJSONObject(i);
                    String toChange = (String) conf.get("changeTo");

                    JSONArray regexp = (JSONArray) conf.get("regexp");

                    for (int reg = 0; reg < regexp.length(); reg++) {
                        Pattern pattern = Pattern.compile((String) regexp.get(reg), Pattern.CASE_INSENSITIVE);

                        Matcher matcher = pattern.matcher(lines.get(line));
                        while (matcher.find()) {
                            replaceLine = lines.get(line).replace((CharSequence) regexp.get(reg), (CharSequence) toChange);
                        }
                    }
                }
                toChangeLine += replaceLine + "\n";
            }

            if(Files.exists(Paths.get(pathSaveFile))){
                Files.delete(Paths.get(pathSaveFile));

            }
            Path saveFile = Files.createFile(Paths.get(pathSaveFile));
            String reportString = "Анализируемый текст: " + "\n" + analysLine + "\n" + "Результат:" + "\n" + toChangeLine;

            Files.writeString(saveFile, reportString);



        }
    }
    catch (IOException e) {
        throw new RuntimeException(e);
    }

}