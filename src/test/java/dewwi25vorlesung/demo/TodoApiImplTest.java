package dewwi25vorlesung.demo;

import dewwi25vorlesung.demo.model.DeleteTodo200Response;
import dewwi25vorlesung.demo.model.Todo;
import dewwi25vorlesung.demo.model.TodoInput;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TodoApiImplTest {

	@InjectMocks
	private TodosApiImpl todoApi;

	@Test
	void listTodosReturnsEmptyListInitially() {
		ResponseEntity<List<Todo>> response = todoApi.listTodos();

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertNotNull(response.getBody());
		assertTrue(response.getBody().isEmpty());
	}

	@Test
	void createTodoReadsInputAndReturnsCreatedTodo() {
		TodoInput todoInput = mock(TodoInput.class);
		when(todoInput.getTask()).thenReturn("Buy milk");
		when(todoInput.getCompleted()).thenReturn(false);

		ResponseEntity<Todo> response = todoApi.createTodo(todoInput);

		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		Todo created = response.getBody();
		assertNotNull(created);
		assertEquals(1, created.getId());
		assertEquals("Buy milk", created.getTask());
		assertEquals(false, created.getCompleted());
		verify(todoInput).getTask();
		verify(todoInput).getCompleted();
	}

	// ---- Eigene Unit Tests ----

	@Test
	void getTodoByIdReturnsNotFoundForUnknownId() {
		ResponseEntity<Todo> response = todoApi.getTodoById(42);

		assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
		assertNull(response.getBody());
	}

	@Test
	void updateTodoChangesExistingTodo() {
		TodoInput createInput = new TodoInput();
		createInput.setTask("Buy milk");
		createInput.setCompleted(false);
		Integer id = todoApi.createTodo(createInput).getBody().getId();

		TodoInput updateInput = new TodoInput();
		updateInput.setTask("Buy oat milk");
		updateInput.setCompleted(true);
		ResponseEntity<Todo> response = todoApi.updateTodo(id, updateInput);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		Todo updated = todoApi.getTodoById(id).getBody();
		assertNotNull(updated);
		assertEquals("Buy oat milk", updated.getTask());
		assertEquals(true, updated.getCompleted());
	}

	@Test
	void deleteTodoRemovesTodo() {
		TodoInput todoInput = mock(TodoInput.class);
		when(todoInput.getTask()).thenReturn("Clean room");
		when(todoInput.getCompleted()).thenReturn(false);
		Integer id = todoApi.createTodo(todoInput).getBody().getId();

		ResponseEntity<DeleteTodo200Response> deleteResponse = todoApi.deleteTodo(id);

		assertEquals(HttpStatus.OK, deleteResponse.getStatusCode());
		assertEquals(HttpStatus.NOT_FOUND, todoApi.getTodoById(id).getStatusCode());
		assertTrue(todoApi.listTodos().getBody().isEmpty());
	}

}
