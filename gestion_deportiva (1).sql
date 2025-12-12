-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 16-11-2025 a las 23:50:04
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `gestion_deportiva`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `administrative_records`
--

CREATE TABLE `administrative_records` (
  `id` bigint(20) NOT NULL,
  `address` text DEFAULT NULL,
  `amount` double DEFAULT NULL,
  `description` text DEFAULT NULL,
  `document` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `notes` text DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `start_date` date DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `attendances`
--

CREATE TABLE `attendances` (
  `id` bigint(20) NOT NULL,
  `justification` text DEFAULT NULL,
  `status` varchar(255) NOT NULL,
  `training_id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categories`
--

CREATE TABLE `categories` (
  `id` bigint(20) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `categories`
--

INSERT INTO `categories` (`id`, `description`, `name`) VALUES
(1, '', 'sub 15'),
(2, 'Categoría para jugadores de 16-18 años', 'Juvenil'),
(3, 'Categoría para jugadores mayores de 18 años', 'Senior');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `competitions`
--

CREATE TABLE `competitions` (
  `id` bigint(20) NOT NULL,
  `date` date DEFAULT NULL,
  `goals_against` int(11) DEFAULT NULL,
  `goals_for` int(11) DEFAULT NULL,
  `location` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `opponent` varchar(255) DEFAULT NULL,
  `result` varchar(255) DEFAULT NULL,
  `status` int(11) DEFAULT NULL,
  `time` time(6) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `team_id` bigint(20) NOT NULL,
  `description` text DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  `start_date` date DEFAULT NULL,
  `category_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `entrenador_equipo`
--

CREATE TABLE `entrenador_equipo` (
  `id` bigint(20) NOT NULL,
  `fecha_asignacion` datetime(6) NOT NULL,
  `entrenador_id` bigint(20) NOT NULL,
  `equipo_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `evaluations`
--

CREATE TABLE `evaluations` (
  `id` bigint(20) NOT NULL,
  `notes` text DEFAULT NULL,
  `score` int(11) DEFAULT NULL,
  `type` varchar(255) NOT NULL,
  `training_id` bigint(20) NOT NULL,
  `user_id` bigint(20) NOT NULL,
  `evaluator_id` bigint(20) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `recommendations` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `financial_movements`
--

CREATE TABLE `financial_movements` (
  `id` bigint(20) NOT NULL,
  `amount` double DEFAULT NULL,
  `category` varchar(255) DEFAULT NULL,
  `concept` varchar(255) DEFAULT NULL,
  `description` text DEFAULT NULL,
  `movement_date` date DEFAULT NULL,
  `reference` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `matches`
--

CREATE TABLE `matches` (
  `id` bigint(20) NOT NULL,
  `goals_away` int(11) DEFAULT NULL,
  `goals_home` int(11) DEFAULT NULL,
  `location` varchar(255) DEFAULT NULL,
  `match_date` datetime(6) DEFAULT NULL,
  `round` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `team_away_id` bigint(20) NOT NULL,
  `team_home_id` bigint(20) NOT NULL,
  `tournament_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `payments`
--

CREATE TABLE `payments` (
  `id` bigint(20) NOT NULL,
  `amount` double DEFAULT NULL,
  `concept` varchar(255) DEFAULT NULL,
  `due_date` date DEFAULT NULL,
  `notes` text DEFAULT NULL,
  `payment_date` date DEFAULT NULL,
  `payment_method` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `roles`
--

CREATE TABLE `roles` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `roles`
--

INSERT INTO `roles` (`id`, `name`) VALUES
(1, 'ADMIN'),
(3, 'DEPORTISTA'),
(2, 'ENTRENADOR');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `teams`
--

CREATE TABLE `teams` (
  `id` bigint(20) NOT NULL,
  `description` varchar(255) DEFAULT NULL,
  `logo` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `status` int(11) DEFAULT NULL,
  `category_id` bigint(20) NOT NULL,
  `trainer_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `teams`
--

INSERT INTO `teams` (`id`, `description`, `logo`, `name`, `status`, `category_id`, `trainer_id`) VALUES
(1, 'Equipo de la categoría juvenil', NULL, 'Leones Juvenil', 1, 2, NULL),
(2, 'Equipo de la categoría senior', NULL, 'Leones Senior', 1, 3, NULL);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `team_stats`
--

CREATE TABLE `team_stats` (
  `id` bigint(20) NOT NULL,
  `goals_against` int(11) DEFAULT NULL,
  `goals_for` int(11) DEFAULT NULL,
  `matches_drawn` int(11) DEFAULT NULL,
  `matches_lost` int(11) DEFAULT NULL,
  `matches_played` int(11) DEFAULT NULL,
  `matches_won` int(11) DEFAULT NULL,
  `trainings_completed` int(11) DEFAULT NULL,
  `team_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tournaments`
--

CREATE TABLE `tournaments` (
  `id` bigint(20) NOT NULL,
  `description` text DEFAULT NULL,
  `end_date` date DEFAULT NULL,
  `location` varchar(255) DEFAULT NULL,
  `max_teams` int(11) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `start_date` date DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  `type` varchar(255) DEFAULT NULL,
  `category_id` bigint(20) NOT NULL,
  `format` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tournament_teams`
--

CREATE TABLE `tournament_teams` (
  `id` bigint(20) NOT NULL,
  `goals_against` int(11) DEFAULT NULL,
  `goals_for` int(11) DEFAULT NULL,
  `matches_drawn` int(11) DEFAULT NULL,
  `matches_lost` int(11) DEFAULT NULL,
  `matches_played` int(11) DEFAULT NULL,
  `matches_won` int(11) DEFAULT NULL,
  `points` int(11) DEFAULT NULL,
  `team_id` bigint(20) NOT NULL,
  `tournament_id` bigint(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `trainings`
--

CREATE TABLE `trainings` (
  `id` bigint(20) NOT NULL,
  `date` date DEFAULT NULL,
  `description` text DEFAULT NULL,
  `duration` int(11) DEFAULT NULL,
  `location` varchar(255) DEFAULT NULL,
  `time` time(6) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `category_id` bigint(20) NOT NULL,
  `team_id` bigint(20) NOT NULL,
  `trainer_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `trainings`
--

INSERT INTO `trainings` (`id`, `date`, `description`, `duration`, `location`, `time`, `title`, `category_id`, `team_id`, `trainer_id`) VALUES
(1, '2025-11-16', 'resistencia fisica ', 120, 'sede bogota', '07:25:00.000000', 'resistencia ', 2, 1, 118);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `users`
--

CREATE TABLE `users` (
  `id` bigint(20) NOT NULL,
  `document` varchar(255) DEFAULT NULL,
  `email` varchar(255) NOT NULL,
  `enabled` bit(1) NOT NULL,
  `name` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `player_status` varchar(255) DEFAULT NULL,
  `position` varchar(255) DEFAULT NULL,
  `username` varchar(255) NOT NULL,
  `category_id` bigint(20) DEFAULT NULL,
  `role_id` bigint(20) NOT NULL,
  `team_id` bigint(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `users`
--

INSERT INTO `users` (`id`, `document`, `email`, `enabled`, `name`, `password`, `phone`, `player_status`, `position`, `username`, `category_id`, `role_id`, `team_id`) VALUES
(1, '', 'admin@sportbemy.com', b'1', 'Administrador', '$2a$10$it8co6QaTmsYkqsscZYC/uueVLTAWZMP5YrXlpqqR13/qZqWAWevO', '', 'activo', '', 'admin@sportbemy.com', NULL, 1, NULL),
(118, '11111111111', 'luisalopez11@gmail.com', b'1', 'luisa lopez11', '$2a$10$mPoXPaWr8GtQbGEd5W.JK..gMTa2w90Z6OwhpRLjhj63yhFTTRvJW', '3133333333', 'activo', '', 'luisalopez11@gmail.com', NULL, 2, NULL),
(121, '11111111111', 'jfalla@gmail.com', b'1', 'julian falla', '$2a$10$s0hpkJu4UQQuoKGH0CNXuO08H4EkAuZs.XLpy9k8s9iPJeksV6tWi', '3133333333', 'activo', 'lateral', 'jfalla@gmail.com', NULL, 3, NULL),
(156, '87654321', 'entrenador@sportbemy.com', b'1', 'Entrenador Principal', '$2a$10$ttN0dL0dhXYKSS6SkQ0B4.B/pHo83zMVVw9JKIPQsIh6XN8yCBQMq', '555-0456', 'activo', 'Entrenador Principal', 'entrenador@sportbemy.com', NULL, 2, NULL);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `administrative_records`
--
ALTER TABLE `administrative_records`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKfh8o0y4j2c1tml9e080it6yd` (`user_id`);

--
-- Indices de la tabla `attendances`
--
ALTER TABLE `attendances`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKos8m1nq9c584cpoq9w2eoep8s` (`training_id`,`user_id`),
  ADD KEY `FK8o39cn3ghqwhccyrrqdesttr8` (`user_id`);

--
-- Indices de la tabla `categories`
--
ALTER TABLE `categories`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `competitions`
--
ALTER TABLE `competitions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK56hrfrditxe9ygo4kr5bht8jk` (`team_id`),
  ADD KEY `FKl6scrtah8fs6cb6doo33nhcmj` (`category_id`);

--
-- Indices de la tabla `entrenador_equipo`
--
ALTER TABLE `entrenador_equipo`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKnsv6hsx5hf2uxxro4eyar6rxe` (`entrenador_id`,`equipo_id`),
  ADD KEY `FKmyjv1tul1ufijdhvgi602qk3p` (`equipo_id`);

--
-- Indices de la tabla `evaluations`
--
ALTER TABLE `evaluations`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKowxjjr4xluqub2i32bypxhuw1` (`training_id`),
  ADD KEY `FK4prhys5t43v3cce1q09qcljhe` (`user_id`),
  ADD KEY `FKqihdmjba0yaamhjp8gr00c27m` (`evaluator_id`);

--
-- Indices de la tabla `financial_movements`
--
ALTER TABLE `financial_movements`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKa4xpw2mwqfiw3s8e7kvk3888v` (`user_id`);

--
-- Indices de la tabla `matches`
--
ALTER TABLE `matches`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK62exmfp0fe75e8no3h7l7rgg2` (`team_away_id`),
  ADD KEY `FKdvjykmsqlrnsxr16nfsvxox3x` (`team_home_id`),
  ADD KEY `FKeeniokyjgo5k6rmhjujatn27i` (`tournament_id`);

--
-- Indices de la tabla `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKj94hgy9v5fw1munb90tar2eje` (`user_id`);

--
-- Indices de la tabla `roles`
--
ALTER TABLE `roles`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKofx66keruapi6vyqpv6f2or37` (`name`);

--
-- Indices de la tabla `teams`
--
ALTER TABLE `teams`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FK1nljdnabm5n924oe80llg10pj` (`category_id`),
  ADD KEY `FK9p2w7atoid3gvldv0r97oex64` (`trainer_id`);

--
-- Indices de la tabla `team_stats`
--
ALTER TABLE `team_stats`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKtfkmj1p547enmtmhd93mesj2d` (`team_id`);

--
-- Indices de la tabla `tournaments`
--
ALTER TABLE `tournaments`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKsshy3kppp6u0vgn166f80cki2` (`category_id`);

--
-- Indices de la tabla `tournament_teams`
--
ALTER TABLE `tournament_teams`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UKkeer8uokevmvyilfmdc6uvtd9` (`tournament_id`,`team_id`),
  ADD KEY `FKfdh1y15gds2l1e08j7qlhm9e2` (`team_id`);

--
-- Indices de la tabla `trainings`
--
ALTER TABLE `trainings`
  ADD PRIMARY KEY (`id`),
  ADD KEY `FKtm68ski7juk88qcql9qy8wp1l` (`category_id`),
  ADD KEY `FK8icamwtya011hiku5exg2vcv9` (`team_id`),
  ADD KEY `FKjald49mkif9ikg1i48qjuu7mn` (`trainer_id`);

--
-- Indices de la tabla `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`),
  ADD UNIQUE KEY `UKr43af9ap4edm43mmtq01oddj6` (`username`),
  ADD KEY `FKarx2fw0li5fodwh99f3eeqb5` (`category_id`),
  ADD KEY `FKp56c1712k691lhsyewcssf40f` (`role_id`),
  ADD KEY `FKfjws1rdruab2bqg7qipoqf65r` (`team_id`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `administrative_records`
--
ALTER TABLE `administrative_records`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `attendances`
--
ALTER TABLE `attendances`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `categories`
--
ALTER TABLE `categories`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `competitions`
--
ALTER TABLE `competitions`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `entrenador_equipo`
--
ALTER TABLE `entrenador_equipo`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `evaluations`
--
ALTER TABLE `evaluations`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `financial_movements`
--
ALTER TABLE `financial_movements`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `matches`
--
ALTER TABLE `matches`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `payments`
--
ALTER TABLE `payments`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `roles`
--
ALTER TABLE `roles`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=322;

--
-- AUTO_INCREMENT de la tabla `teams`
--
ALTER TABLE `teams`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `team_stats`
--
ALTER TABLE `team_stats`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `tournaments`
--
ALTER TABLE `tournaments`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `tournament_teams`
--
ALTER TABLE `tournament_teams`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `trainings`
--
ALTER TABLE `trainings`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=157;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `administrative_records`
--
ALTER TABLE `administrative_records`
  ADD CONSTRAINT `FKfh8o0y4j2c1tml9e080it6yd` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Filtros para la tabla `attendances`
--
ALTER TABLE `attendances`
  ADD CONSTRAINT `FK8o39cn3ghqwhccyrrqdesttr8` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKdlsgwqlakkpeitn5lsw9hhndh` FOREIGN KEY (`training_id`) REFERENCES `trainings` (`id`);

--
-- Filtros para la tabla `competitions`
--
ALTER TABLE `competitions`
  ADD CONSTRAINT `FK56hrfrditxe9ygo4kr5bht8jk` FOREIGN KEY (`team_id`) REFERENCES `teams` (`id`),
  ADD CONSTRAINT `FKl6scrtah8fs6cb6doo33nhcmj` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`);

--
-- Filtros para la tabla `entrenador_equipo`
--
ALTER TABLE `entrenador_equipo`
  ADD CONSTRAINT `FK9bvmo0dgubsyfu7r5n44pw5y9` FOREIGN KEY (`entrenador_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKmyjv1tul1ufijdhvgi602qk3p` FOREIGN KEY (`equipo_id`) REFERENCES `teams` (`id`);

--
-- Filtros para la tabla `evaluations`
--
ALTER TABLE `evaluations`
  ADD CONSTRAINT `FK4prhys5t43v3cce1q09qcljhe` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKowxjjr4xluqub2i32bypxhuw1` FOREIGN KEY (`training_id`) REFERENCES `trainings` (`id`),
  ADD CONSTRAINT `FKqihdmjba0yaamhjp8gr00c27m` FOREIGN KEY (`evaluator_id`) REFERENCES `users` (`id`);

--
-- Filtros para la tabla `financial_movements`
--
ALTER TABLE `financial_movements`
  ADD CONSTRAINT `FKa4xpw2mwqfiw3s8e7kvk3888v` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Filtros para la tabla `matches`
--
ALTER TABLE `matches`
  ADD CONSTRAINT `FK62exmfp0fe75e8no3h7l7rgg2` FOREIGN KEY (`team_away_id`) REFERENCES `teams` (`id`),
  ADD CONSTRAINT `FKdvjykmsqlrnsxr16nfsvxox3x` FOREIGN KEY (`team_home_id`) REFERENCES `teams` (`id`),
  ADD CONSTRAINT `FKeeniokyjgo5k6rmhjujatn27i` FOREIGN KEY (`tournament_id`) REFERENCES `tournaments` (`id`);

--
-- Filtros para la tabla `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `FKj94hgy9v5fw1munb90tar2eje` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

--
-- Filtros para la tabla `teams`
--
ALTER TABLE `teams`
  ADD CONSTRAINT `FK1nljdnabm5n924oe80llg10pj` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`),
  ADD CONSTRAINT `FK9p2w7atoid3gvldv0r97oex64` FOREIGN KEY (`trainer_id`) REFERENCES `users` (`id`);

--
-- Filtros para la tabla `team_stats`
--
ALTER TABLE `team_stats`
  ADD CONSTRAINT `FKtfkmj1p547enmtmhd93mesj2d` FOREIGN KEY (`team_id`) REFERENCES `teams` (`id`);

--
-- Filtros para la tabla `tournaments`
--
ALTER TABLE `tournaments`
  ADD CONSTRAINT `FKsshy3kppp6u0vgn166f80cki2` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`);

--
-- Filtros para la tabla `tournament_teams`
--
ALTER TABLE `tournament_teams`
  ADD CONSTRAINT `FKfdh1y15gds2l1e08j7qlhm9e2` FOREIGN KEY (`team_id`) REFERENCES `teams` (`id`),
  ADD CONSTRAINT `FKkbbpiasv8aqbh6uwc1m0wlvw4` FOREIGN KEY (`tournament_id`) REFERENCES `tournaments` (`id`);

--
-- Filtros para la tabla `trainings`
--
ALTER TABLE `trainings`
  ADD CONSTRAINT `FK8icamwtya011hiku5exg2vcv9` FOREIGN KEY (`team_id`) REFERENCES `teams` (`id`),
  ADD CONSTRAINT `FKjald49mkif9ikg1i48qjuu7mn` FOREIGN KEY (`trainer_id`) REFERENCES `users` (`id`),
  ADD CONSTRAINT `FKtm68ski7juk88qcql9qy8wp1l` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`);

--
-- Filtros para la tabla `users`
--
ALTER TABLE `users`
  ADD CONSTRAINT `FKarx2fw0li5fodwh99f3eeqb5` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`),
  ADD CONSTRAINT `FKfjws1rdruab2bqg7qipoqf65r` FOREIGN KEY (`team_id`) REFERENCES `teams` (`id`),
  ADD CONSTRAINT `FKp56c1712k691lhsyewcssf40f` FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
