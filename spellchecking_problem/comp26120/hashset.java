package comp26120;
import java.lang.Math;
import java.util.*;

public class hashset implements set<String> {
    int verbose;
    HashingModes mode;

    speller_config config;

    cell[] cells;
    int size;
    int num_entries = 0; // number of cells in_use
    int colls =0;
    // This is  a cell structure assuming Open Addressing
    // You wil need alternative data-structures for separate chaining
    public class cell { // hash-table entry
	    String element; // only data is the key itself
	    state state;
    }
    public static enum state {
	    empty,
	    in_use,
	    deleted;
    }
    public hashset(speller_config config) {
	    verbose = config.verbose;
    	mode = HashingModes.getHashingMode(config.mode);
      size = config.init_size;
      cells = new cell[size];

      for(int i =0; i < size; i++){

       cell c = new cell();
       c.element = "";
       c.state = state.empty;
       cells[i] = c;

    }

    }
    // Helper functions for finding prime numbers
    public boolean isPrime (int n)
    {
	    for (int i = 2; i*i <= n; i++)
	       if (n % i == 0)
		        return false;
	    return true;
    }

    public int nextPrime(int n)
    {
	    int i = n;
	    while (!isPrime(i)) {
	      i++;
	    }
	    return i;
    }
    public int mod(int a,int b){

      return (((a % b) + b) % b);
    }
    public static void main(String args[]){

      return;
    }
    public void insert (String value)
    {
    if(mode != HashingModes.HASH_2_SEPARATE_CHAINING || mode != HashingModes.HASH_1_SEPARATE_CHAINING)
    {
       float load_fct = (float)num_entries/size;
       if(load_fct >0.5)
       {
          cell[] temps = new cell[size];
          for(int i = 0; i<size; i++)
             temps[i] = cells[i];

          size = size * 2;
          cells = new cell[size];
          num_entries = 0;

          for(int i =0; i<size; i++)
          {
              cell a = new cell();
              a.element = "";
              a.state = state.empty;
              cells[i] = a;
           }

           for(int i = 0; i<size/2; i++)
              if(temps[i].state != state.empty)
               insert(temps[i].element);
       }

    }

    if(mode == HashingModes.HASH_1_LINEAR_PROBING)


    {
       for (int i=0; i<size; i++)
        if (cells[mod(i+hash_fct1(value), size)].state == state.empty)
        {
          cells[mod(i+hash_fct1(value), size)].state = state.in_use;
          cells[mod(i+hash_fct1(value), size)].state = state.in_use;
            cells[mod(i+hash_fct1(value), size)].element = value;
            num_entries ++;
          break;
        }
        else colls++;
    }

    if(mode == HashingModes.HASH_2_LINEAR_PROBING)
    {  for (int i =0; i< size; i++){
         if (cells[mod(i+hash_fct2(value), size)].state == state.empty)
          { cells[mod(i+hash_fct2(value), size)].state = state.in_use;
            cells[mod(i+hash_fct2(value), size)].element = value;
            num_entries++;
            break;
          }
         else
           colls ++;
    }}
    if(mode == HashingModes.HASH_1_QUADRATIC_PROBING)
    {  for (int i =0; i< size; i++){
         if (cells[mod(i*i+hash_fct1(value), size)].state == state.empty)
          { cells[mod(i*i+hash_fct1(value), size)].state = state.in_use;
            cells[mod(i*i+hash_fct1(value), size)].element = value;
           num_entries++;
           break;
          }
        else
          colls ++;
    }}
    if(mode == HashingModes.HASH_2_QUADRATIC_PROBING)
    {  for (int i =0; i< size; i++){
         if (cells[mod(i*i+hash_fct2(value), size)].state == state.empty)
          { cells[mod(i*i+hash_fct2(value), size)].state = state.in_use;
            cells[mod(i*i+hash_fct2(value), size)].element = value;
            num_entries++;
            break;
         }
        else
          colls ++;
    }}
    if(mode == HashingModes.HASH_1_DOUBLE_HASHING)
    {  for (int i =0; i< size; i++){
         if (cells[mod(hash_fct1(value) + (i * hash_fct2(value)), size)].state == state.empty)
          { cells[mod(hash_fct1(value) + (i * hash_fct2(value)), size)].state = state.in_use;
            cells[mod(hash_fct1(value) + (i * hash_fct2(value)), size)].element = value;
            num_entries++;
            break;
           }
         else
          colls ++;
    }}
    if(mode == HashingModes.HASH_2_DOUBLE_HASHING)
    {  for (int i = 0; i< size; i++){
         if (cells[mod(hash_fct2(value) + (i * hash_fct1(value)), size)].state == state.empty)
          {cells[mod(hash_fct2(value) + (i * hash_fct1(value)), size)].element = value;
           cells[mod(hash_fct2(value) + (i * hash_fct1(value)), size)].state = state.in_use;
           num_entries++;
           break;
          }
        else
           colls ++;
       }}
    }

	// TODO code for looking up in hash table
    public boolean find (String value)
    {
     for(int i =0; i<size; i++)
        if( cells[i].element.equals(value) == true)
          return true;
     return false;
    }

    public void print_set ()
    {
	// TODO code for printing hash table
    for(int i =0; i<size;i++)
      System.out.println(cells[i].element + "  ");
    System.out.println("\n");
    }

    public void print_stats ()
    {
	//  code for printing statistic
       System.out.println("Average of collissions is:" + colls / num_entries);
    }

    // Hashing Modes

    public enum HashingModes {
    	HASH_1_LINEAR_PROBING, // =0 in mode flag
        HASH_1_QUADRATIC_PROBING, // =1,
        HASH_1_DOUBLE_HASHING, //=2,
        HASH_1_SEPARATE_CHAINING, // =3,
        HASH_2_LINEAR_PROBING, // =4,
        HASH_2_QUADRATIC_PROBING, // =5,
        HASH_2_DOUBLE_HASHING, // =6,
        HASH_2_SEPARATE_CHAINING; // =7

	public static HashingModes getHashingMode(int i) {
	    switch (i) {
	    case 1:
		return HASH_1_QUADRATIC_PROBING;
	    case 2:
		return HASH_1_DOUBLE_HASHING;
	    case 3:
		return HASH_1_SEPARATE_CHAINING;
	    case 4:
		return HASH_2_LINEAR_PROBING;
	    case 5:
		return HASH_2_QUADRATIC_PROBING;
	    case 6:
		return HASH_2_DOUBLE_HASHING;
	    case 7:
		return HASH_2_SEPARATE_CHAINING;
	    default:
		return HASH_1_LINEAR_PROBING;
	    }
	}
    }

    public int hash_fct1(String word){
    int ascii_sum = 0;
    for(int i =0; i< word.length(); i++)
      {
        ascii_sum = ascii_sum + (int)word.charAt(i);
      }
    int x = mod(ascii_sum, size);
    return x;
    }

    public int hash_fct2(String word){
     int c_pow = word.length() -1;
     int pol_sum = 0;
     for(int i = 0; i< word.length();i++){
       pol_sum = pol_sum + (int)word.charAt(i)*(int)Math.pow(31,c_pow);
       c_pow = c_pow - 1;
     }
     int y = mod(pol_sum, size);
     return y;

    }


}
