class Cell
{
    private int id;
    private String name;
    private long taskCode;
    private String description;
    private Cell right;
    private Cell left;

    public void setId ( int id )
    {
        this.id = id;
    }

    public void setName ( String name )
    {
        this.name = name;
    }

    public void setTaskCode ( long taskCode )
    {
        this.taskCode = taskCode;
    }

    public void setDescription ( String description )
    {
        this.description = description;
    }

    public void setRight ( Cell right )
    {
        this.right = right;
    }

    public void setLeft ( Cell left )
    {
        this.left = left;
    }

    public int getId ( )
    {
        return this.id;
    }

    public String getName ( )
    {
        return this.name;
    }

    public long getTaskCode ( )
    {
        return this.taskCode;
    }

    public String getDescription ( )
    {
        return this.description;
    }

    public Cell getRight ( )
    {
        return this.right;
    }

    public Cell getLeft ( )
    {
        return this.left;
    }

    public Cell ( )
    {
        this.id = 0;
        this.name = "";
        this.taskCode = - 1;
        this.description = "";
        this.right = null;
        this.left = null;
    }

    public Cell ( int id, String name, long taskCode, String description )
    {
        this.id = id;
        this.name = name;
        this.taskCode = taskCode;
        this.description = description;
        this.right = null;
        this.left = null;
    }

    public String toString ( )
    {
        return this.id + " " + this.name + " " + this.taskCode + " " + this.description;
    }
}

class Tree
{
    private static Cell root;

    public Tree ( )
    {
        root = null;
    }

    private Cell createNewCell ( int id, String name, long taskCode, String description )
    {
        return new Cell ( id, name, taskCode, description );
    }

    public Cell addNewTask ( int id, String name, long taskCode, String description )
    {
        if ( id > 0 && ! name.trim ( ).equals ( "" ) && taskCode > 0 && ! description.trim ( ).equals ( "" ) )
        {
            return  createNewCell ( id, name, taskCode, description );
        } else
            {
                throw new IllegalArgumentException ( "Error to add new task" );
            }
    }

    public Cell rotateRight ( Cell node )
    {
        Cell newNode = node.getLeft ( );
        node.setLeft ( newNode.getRight ( ) );
        newNode.setRight ( node );
        return newNode;
    }

    private Cell insertRec ( Cell current, Cell newCell )
    {
        if ( current == null )
        {
            return newCell;
        }

        if ( newCell.getId ( ) < current.getId ( ) )
        {
            current.setLeft ( insertRec ( current.getLeft ( ), newCell ) );
            current = rotateRight ( current );
        } else
            {
                current.setRight ( insertRec ( current.getRight ( ), newCell ) );
            }

        return current;
    }

    public void insert ( int id, String name, long taskCode, String description )
    {
        Cell newCell = new Cell ( id, name, taskCode, description );
        root = insertRec ( root, newCell );
    }

    private String searchCell ( Cell node, int id )
    {
        if ( node == null )
        {
            return "Not found";
        }

        if ( node.getId ( ) == id )
        {
            return node.toString ( );
        } else if ( node.getId ( ) > id )
            {
                return searchCell ( node.getLeft ( ), id );
            } else
                {
                    return searchCell ( node.getRight ( ), id );
                }
    }

    private String searchCell ( Cell node, String name )
    {
        if ( node == null )
        {
            return "Not found";
        }
        
        if ( node.getName ( ).trim ( ).toLowerCase ( ).equals ( name.trim ( ).toLowerCase ( ) ) )
        {
            return node.toString ( );
        } 

        String left = searchCell ( node.getLeft ( ), name );

        if ( ! left.equals ( "Not found" ) )
        {
            return left;
        }

        return searchCell ( node.getRight ( ), name );
    }
    
    public void search ( int id )
    {
        String returnSearchCell = searchCell ( root, id );
        System.out.println ( returnSearchCell );
    }

    public void search ( String name )
    {
        String returnSearchCell = searchCell ( root, name );
        System.out.println ( returnSearchCell );
    }

    public void remove ( int id )
    {
        root = removeRec ( root, id );
    }

    private Cell removeRec ( Cell node, int id )
    {
        if ( node == null )
        {
            return null;
        }

        if ( node.getId ( ) > id )
        {
            node.setLeft ( removeRec ( node.getLeft ( ), id ) );
        } else if ( node.getId ( ) < id )
            {
                node.setRight ( removeRec ( node.getRight ( ), id ) );
            } else
                {
                    if ( node.getLeft ( ) == null && node.getRight ( ) == null ) return null;

                    if ( node.getLeft ( ) == null ) return node.getRight ( );
                    if ( node.getRight ( ) == null ) return node.getLeft ( );

                    Cell twoChild = node.getRight ( );
                    while ( twoChild.getLeft ( ) != null ) twoChild = twoChild.getLeft ( );

                    node.setId ( twoChild.getId ( ) );
                    node.setName ( twoChild.getName ( ) );
                    node.setTaskCode ( twoChild.getTaskCode ( ) );
                    node.setDescription ( twoChild.getDescription ( ) );

                    node.setRight ( removeRec ( node.getRight ( ), twoChild.getId ( ) ) );
                }

        return node;
    }

    private void preOrder ( Cell node )
    {
        if ( node != null )
        {
            preOrder ( node.getLeft ( ) );
            System.out.println ( node.toString ( ) );
            preOrder ( node.getRight ( ) );
        }
    }

    public void show ( )
    {
        preOrder ( root );
    }
}

public class TaskManager
{
    public static void tests ( )
    {
        Tree tree = new Tree ( );

        tree.insert ( 10, "Acordar", 1233123, "Nao sei" );
        tree.insert ( 5, "Escovar dentes", 234234, "Banheiro" );
        tree.insert ( 15, "Café", 987654, "Cozinha" );
        tree.insert ( 1, "Alongar", 111111, "Sala" );

        tree.search ( 1 );
        tree.search ( 2 );
        tree.search ( "   acordar" );
        tree.search ( "Errado" );

        System.out.println ( );

        tree.remove ( 5 );
        tree.show ( );
    }
    
    public static void main ( String [ ] args )
    {
        /*
         * tests ( );
        */
    }
}
