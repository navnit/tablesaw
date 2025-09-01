package tech.tablesaw.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ColumnNameCaseSensitivityTest {

  @Test
  public void allowsColumnsThatDifferOnlyByCase() {
    StringColumn lower = StringColumn.create("name", new String[] {"a"});
    StringColumn upper = StringColumn.create("NAME", new String[] {"b"});

    Table t = Table.create(lower, upper);

    assertEquals(2, t.columnCount());
    assertEquals(lower, t.column("name"));
    assertEquals(upper, t.column("NAME"));
    assertThrows(IllegalStateException.class, () -> t.column("Name"));
  }
}
