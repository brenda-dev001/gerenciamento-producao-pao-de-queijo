package com.example.p2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.p2.controller.FilialController
import com.example.p2.controller.PaoController
import com.example.p2.view.AtualizarFilialTela
import com.example.p2.view.AtualizarPaoDeQueijoTela
import com.example.p2.view.Estatisticas
import com.example.p2.view.FilialTela
import com.example.p2.view.InserirFilialTela
import com.example.p2.view.InserirPaoDeQueijoTela
import com.example.p2.view.PaoDeQueijoTela
import com.example.p2.view.ResultadoEstatisticaTela
import com.example.p2.view.TelaInicial

@Composable
fun AppNavigation(
    filialController: FilialController,
    paoController: PaoController
){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "telaInicial"
    ){

        composable("telaInicial"){
            TelaInicial(
                onUnidadesClick = {
                    navController.navigate("filiais")
                },
                onEstatisticasClick = {
                    navController.navigate("estatisticas")
                }
            )
        }

        composable("filiais"){
            FilialTela(
                filialController,
                onVoltarClick = {
                    navController.popBackStack()
                },
                onInserirClick = {
                    navController.navigate("inserirFilialTela")
                },
                onAtualizarClick = { filial ->
                    navController.navigate("editar_filial/${filial.id}")
                },
                onPaoDeQueijoClick = {filial ->
                    navController.navigate("pao_de_queijo_tela/${filial.id}")
                }
            )
        }

        composable("inserirFilialTela"){
            InserirFilialTela(
                filialController,
                onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("editar_filial/{id}"){ entrada ->
            val id = entrada.arguments?.getString("id")
                ?: return@composable

            AtualizarFilialTela(
                controller = filialController,
                id = id,
                onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("pao_de_queijo_tela/{id}"){ entrada ->
            val id = entrada.arguments?.getString("id")
                ?: return@composable

            PaoDeQueijoTela(
                controllerPao = paoController,
                controllerFilial = filialController,
                onInserirClick = {
                    navController.navigate("inserir_pao_de_queijo_tela/${id}")
                },
                onVoltarClick = {
                    navController.popBackStack()
                },
                onAtualizarClick = { pao ->
                    navController.navigate("editar_pao_de_queijo_tela/${pao.id}")
                },
                idFilial = id
            )
        }

        composable("inserir_pao_de_queijo_tela/{id}"){ entrada ->
            val id = entrada.arguments?.getString("id")
                ?: return@composable

            InserirPaoDeQueijoTela(
                fk_id_unidade = id,
                paoController = paoController,
                onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("editar_pao_de_queijo_tela/{id}"){entrada ->
            val id = entrada.arguments?.getString("id")
                ?: return@composable

            AtualizarPaoDeQueijoTela(
                controller = paoController,
                idPaoDeQueijo = id,
                onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("estatisticas"){
            Estatisticas(
                onVoltarClick = {
                    navController.popBackStack()
                },
                resultadoEstatisticaTelaClick = { destino ->
                    navController.navigate("resultado_estatisticas/${destino}")
                }
            )
        }

        composable("resultado_estatisticas/{total_itens}"){ rota ->
            val destino = rota.arguments?.getString("total_itens")
                ?: return@composable

            ResultadoEstatisticaTela(filialController = filialController,
                paoController = paoController, destino = destino, onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("resultado_estatisticas/{pao_mais_caro}"){ rota ->
            val destino = rota.arguments?.getString("pao_mais_caro")
                ?: return@composable

            ResultadoEstatisticaTela(filialController = filialController,
                paoController = paoController, destino = destino, onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("resultado_estatisticas/{maior_aroma}"){ rota ->
            val destino = rota.arguments?.getString("maior_aroma")
                ?: return@composable

            ResultadoEstatisticaTela(filialController = filialController,
                paoController = paoController, destino = destino, onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("resultado_estatisticas/{aparencia_ruim}"){rota ->
            val destino = rota.arguments?.getString("aparencia_ruim")
                ?: return@composable

            ResultadoEstatisticaTela(filialController = filialController,
                paoController = paoController, destino = destino, onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("resultado_estatisticas/{preco_medio}"){rota ->
            val destino = rota.arguments?.getString("preco_medio")
                ?: return@composable

            ResultadoEstatisticaTela(filialController = filialController,
                paoController = paoController, destino = destino, onVoltarClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}