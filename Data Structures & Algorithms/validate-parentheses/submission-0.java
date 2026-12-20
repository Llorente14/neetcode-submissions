class Solution {
    //Buat st baru, lalu push ulang 
    //jika ketemu elemen penutup
    //ambil elemen teratas sembari pop() jika tidak sama dengan penutup (false)
    //jika sama artinya parentheses tu sudah di pop, dan bisa lanjut
    //Cek true jika setelah for loop selesai stack kosong
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        for(Character p : s.toCharArray()){
            if(p == '(' || p == '{' || p == '['){
                st.push(p);
            }else{
                if(st.isEmpty()){
                    return false;
                }
                char top = st.pop();
                if (p == ')' && top != '(') return false;
                if (p == '}' && top != '{') return false;
                if (p == ']' && top != '[') return false;
            }
        }
        return st.isEmpty();
    }
}
