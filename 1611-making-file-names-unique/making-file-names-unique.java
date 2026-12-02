class Solution {
    public String[] getFolderNames(String[] names) {
        String[] str=new String[names.length]; 
        HashMap<String,Integer> hm=new HashMap<>();
        int i=0;
        for(String name:names){

            if(!hm.containsKey(name)){
                str[i]=name;
                hm.put(name,1);
                i++;
            }else{
                
                while(true){

                    String s=name+"("+hm.get(name)+")";

                    hm.put(name,hm.getOrDefault(name,0)+1);

                    if(!hm.containsKey(s)){
                        hm.put(s,1);
                        str[i]=s;
                        i++;
                        break;
                    }
                }
            }
        }
        return str;
    }
}