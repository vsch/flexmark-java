package com.vladsch.flexmark.ext.gfm.tasklist;

import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Document;
import com.vladsch.flexmark.util.ast.Node;
import org.junit.Test;

import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class TaskListItemTest {
    @Test
    public void allParagraphsBelongToTaskListItem() {
        Parser parser = Parser.builder().extensions(Collections.singleton(TaskListExtension.create())).build();
        Document document = parser.parse("- [ ] one\n\n  two\n\n  three\n");
        Node item = document.getFirstChild().getFirstChild();
        assertTrue(item instanceof TaskListItem);

        int count = 0;
        for (Node child : item.getChildren()) {
            assertSame(item, child.getParent());
            assertSame(document, child.getDocument());
            assertEquals(count * 2, child.getStartLineNumber());
            count++;
        }
        assertEquals(3, count);
    }
}
