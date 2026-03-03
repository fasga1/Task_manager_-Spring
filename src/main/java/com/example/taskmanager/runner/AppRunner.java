package com.example.taskmanager.runner;

import com.example.taskmanager.config.AppProperties;
import com.example.taskmanager.model.Priority;
import com.example.taskmanager.model.Status;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.service.TaskService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements CommandLineRunner {

    private final TaskService taskService;
    private final AppProperties appProperties;
    private final ApplicationContext applicationContext;

    public AppRunner(TaskService taskService, 
                     AppProperties appProperties, 
                     ApplicationContext applicationContext) {
        this.taskService = taskService;
        this.appProperties = appProperties;
        this.applicationContext = applicationContext;
    }

    @Override
    public void run(String... args) throws Exception {
        if (applicationContext instanceof ConfigurableApplicationContext cac) {
            cac.registerShutdownHook();
        }

        System.out.println("\nШАГ 1: Приветствие");
        System.out.println("Добро пожаловать в " + appProperties.getAppName() + "! Лимит: " + appProperties.getMaxTasks() + ". Приоритет по умолчанию: " + appProperties.getDefaultPriority());

        System.out.println("\nШАГ 2: Добавление задач");
        taskService.createTask("Task Low", "Desc", Priority.LOW);
        taskService.createTask("Task Medium", "Desc", Priority.MEDIUM);
        taskService.createTask("Task High", "Desc", Priority.HIGH);
        taskService.getAllTasks().forEach(System.out::println);

        System.out.println("\nШАГ 3: Граничные случаи");
        try {
            taskService.createTask("", "Empty Title", Priority.LOW);
        } catch (Exception e) {
            System.out.println("Ошибка валидации: " + e.getMessage());
        }
        try {
            taskService.createTask("Extra 1", "Desc", Priority.LOW);
            taskService.createTask("Extra 2", "Desc", Priority.LOW);
            taskService.createTask("Extra 3", "Desc", Priority.LOW); 
        } catch (Exception e) {
            System.out.println("Ошибка лимита: " + e.getMessage());
        }

        System.out.println("\nШАГ 4: Изменение статусов");
        Task first = taskService.getAllTasks().get(0);
        Task second = taskService.getAllTasks().get(1);
        taskService.updateTaskStatus(first.getId(), Status.IN_PROGRESS);
        taskService.updateTaskStatus(second.getId(), Status.DONE);
        
        System.out.println("Задачи DONE:");
        taskService.getAllTasks().stream()
                .filter(t -> t.getStatus() == Status.DONE)
                .forEach(System.out::println);
        
        System.out.println("Задачи HIGH:");
        taskService.getAllTasks().stream()
                .filter(t -> t.getPriority() == Priority.HIGH)
                .forEach(System.out::println);

        System.out.println("\nШАГ 5: Prototype и ObjectProvider");
        taskService.showStats();

        System.out.println("\nШАГ 6: ApplicationContext");
        TaskRepository manualRepo = applicationContext.getBean(TaskRepository.class);
        System.out.println("Ручное получение репозитория: " + manualRepo.getClass().getSimpleName());
        System.out.println("Всего бинов в контексте: " + applicationContext.getBeanDefinitionCount());
        System.out.println("Бины со словом 'task':");
        for (String name : applicationContext.getBeanDefinitionNames()) {
            if (name.toLowerCase().contains("task")) {
                System.out.println(" - " + name);
            }
        }

        System.out.println("Шаг 7: Переключение профиля");
        taskService.getAllTasks().forEach(System.out::println);


        
        System.out.println("\nШАГ 8: Завершение");
    }
}