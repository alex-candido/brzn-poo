-- Base separada para os testes (serviço "test" do compose).
CREATE DATABASE brzn_test;
\connect brzn_test
CREATE EXTENSION IF NOT EXISTS postgis;
