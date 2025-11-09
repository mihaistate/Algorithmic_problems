package comp26120;

public class bstree implements set<String> {
    int verbose;

    String value;
    bstree left;
    bstree right;

    speller_config config;

    // TODO add fields for statistics
    int num_comps = 0;
    int lft_length = 0;
    int rght_length = 0;

    public bstree(speller_config config) {
	    verbose = config.verbose;
	    this.config = config;
    }


    public int size(){
	// This presumes that if value is not null then (possibly empty) left and right trees exist.
	  if(tree()){
	    return 1 + left.size() + right.size();
   	}
  	return 0;
    }

    public void insert (String value)
    {
    	if(tree()){

         if(value.compareTo(this.value) <0)
            { left.insert(value);
              lft_length = left.lft_length + 1;
              num_comps++;
            }
         else
         if(value.compareTo(this.value)>0)
             {right.insert(value);
              num_comps++;
              rght_length = right.rght_length + 1;
            }
	    //  if tree is not NULL then insert into the correct sub-tree
	  }
	  else{

        this.value = value;
        left = new bstree(config);
        right = new bstree(config);
	    //  otherwise create a new node containing the value and two sub-trees.
	   }
    }

    public boolean find (String value)
    {
	   if(tree()){

         if(value.compareTo(this.value) <0)
            return left.find(value);
         else if(value.compareTo(this.value)>0)
            return right.find(value);
         else if(value.compareTo(this.value) == 0)
            return true;
	    // complete the find function
	            }
   	// if tree is NULL then it contains no values
	  return false;
    }

    private boolean tree() {
    	return (value != null);
    }

    // You can update this if you want
    public void print_set_recursive(int depth)
    {
    	if(tree()){
	      for(int i=0;i<depth;i++){ System.out.print(" "); }
	      System.out.format("%s\n",value);
	      left.print_set_recursive(depth+1);
	      right.print_set_recursive(depth+1);
	              }
    }

    // You can update this if you want
    public void print_set ()
    {
      	System.out.print("Tree:\n");
	      print_set_recursive(0);
    }

    public void print_stats ()
    {
      if(left.lft_length < right.rght_length)
         System.out.println("Stats" + right.rght_length/num_comps);
      else
         System.out.println("Stats" + left.lft_length/num_comps);
	// TODO update code to record and print statistics
    }
}
