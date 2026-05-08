-- =============================================================================
-- OCP17 Exam Simulator – Question Bank
-- Topic  : MODULES_JVM (4 questions)
-- Loaded : automatically on startup via spring.sql.init.data-locations
-- =============================================================================
-- Execution order:
--   1. Hibernate creates tables (ddl-auto=create)
--   2. Spring Boot runs this file (defer-datasource-initialization=true)
-- =============================================================================


-- ─────────────────────────────────────────────────────────────────────────────
-- Q1  SINGLE – requires static
-- ─────────────────────────────────────────────────────────────────────────────
INSERT INTO questions (id, text, code_snippet, type, topic, explanation, reference) VALUES (
  1,
  'Which directive in module-info.java makes a package accessible only at compile-time to other modules?',
  NULL,
  'SINGLE_CHOICE',
  'MODULES_JVM',
  'The ''requires static'' directive declares a compile-time-only (optional at runtime) dependency. ''requires transitive'' propagates the dependency to consumers. ''exports'' makes a package readable by other modules.',
  'OCP17 Study Guide – Chapter 12: Java Modules'
);
INSERT INTO choices (label, text, correct, question_id) VALUES ('A', 'requires',           false, 1);
INSERT INTO choices (label, text, correct, question_id) VALUES ('B', 'requires static',    true,  1);
INSERT INTO choices (label, text, correct, question_id) VALUES ('C', 'requires transitive', false, 1);
INSERT INTO choices (label, text, correct, question_id) VALUES ('D', 'exports',             false, 1);


-- ─────────────────────────────────────────────────────────────────────────────
-- Q2  SINGLE – javac --module-source-path
-- ─────────────────────────────────────────────────────────────────────────────
INSERT INTO questions (id, text, code_snippet, type, topic, explanation, reference) VALUES (
  2,
  'What is the correct command to compile module-info.java and its source files into a module output directory?',
  'javac [OPTIONS] -d mods src/com.app/module-info.java src/com.app/com/app/Main.java',
  'SINGLE_CHOICE',
  'MODULES_JVM',
  'The --module-source-path flag tells javac where to find module source trees and enables multi-module compilation. -classpath is for the unnamed module / legacy code only.',
  'OCP17 Study Guide – Chapter 12: Java Modules'
);
INSERT INTO choices (label, text, correct, question_id) VALUES ('A', 'javac -classpath mods ...',                         false, 2);
INSERT INTO choices (label, text, correct, question_id) VALUES ('B', 'javac --module-source-path src -d mods ...',        true,  2);
INSERT INTO choices (label, text, correct, question_id) VALUES ('C', 'javac --module-path mods ...',                      false, 2);
INSERT INTO choices (label, text, correct, question_id) VALUES ('D', 'javac -sourcepath src -d mods ...',                 false, 2);


-- ─────────────────────────────────────────────────────────────────────────────
-- Q3  MULTI – valid module-info.java directives
-- ─────────────────────────────────────────────────────────────────────────────
INSERT INTO questions (id, text, code_snippet, type, topic, explanation, reference) VALUES (
  3,
  'Which of the following are valid directives inside module-info.java? (Choose all that apply)',
  NULL,
  'MULTIPLE_CHOICE',
  'MODULES_JVM',
  '''exports'', ''requires'', ''opens'', ''uses'', and ''provides'' are valid module directives. ''imports'' and ''implements'' are not module-info directives.',
  'OCP17 Study Guide – Chapter 12: Java Modules'
);
INSERT INTO choices (label, text, correct, question_id) VALUES ('A', 'exports com.example;',             true,  3);
INSERT INTO choices (label, text, correct, question_id) VALUES ('B', 'imports java.util.*;',             false, 3);
INSERT INTO choices (label, text, correct, question_id) VALUES ('C', 'requires java.sql;',              true,  3);
INSERT INTO choices (label, text, correct, question_id) VALUES ('D', 'opens com.example.internal;',     true,  3);
INSERT INTO choices (label, text, correct, question_id) VALUES ('E', 'implements com.example.Service;', false, 3);


-- ─────────────────────────────────────────────────────────────────────────────
-- Q4  SINGLE – requires transitive / implied readability
-- ─────────────────────────────────────────────────────────────────────────────
INSERT INTO questions (id, text, code_snippet, type, topic, explanation, reference) VALUES (
  4,
  'What does ''requires transitive java.logging;'' in module-info.java mean?',
  NULL,
  'SINGLE_CHOICE',
  'MODULES_JVM',
  '''requires transitive'' re-exports the dependency: any module that requires yours automatically also reads java.logging. This is called implied readability.',
  'OCP17 Study Guide – Chapter 12: Java Modules'
);
INSERT INTO choices (label, text, correct, question_id) VALUES ('A', 'java.logging is only needed at runtime',                            false, 4);
INSERT INTO choices (label, text, correct, question_id) VALUES ('B', 'Any module reading this module also reads java.logging',             true,  4);
INSERT INTO choices (label, text, correct, question_id) VALUES ('C', 'java.logging is only needed at compile time',                       false, 4);
INSERT INTO choices (label, text, correct, question_id) VALUES ('D', 'java.logging is optional and may be absent at runtime',             false, 4);