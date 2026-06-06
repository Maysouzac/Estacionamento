import React, { useState, useEffect } from "react";
import api from "./api";

function App() {
  const [vehicles, setVehicles] = useState([]);
  const [placa, setPlaca] = useState("");
  const [cor, setCor] = useState("");
  const [tipo, setTipo] = useState("CARRO");
  const [historico, setHistorico] = useState([]);
  const [ativos, setAtivos] = useState([]);
  const [vagas, setVagas] = useState([]);

  useEffect(() => {
    listar();
    carregarAtivos();
    carregarVagas();
    carregarHistorico();
  }, []);

  const listar = async () => {
    const res = await api.get("/vehicles");
    setVehicles(res.data);
  };

    const carregarHistorico = async () => {
        const res = await api.get("/parking/historico");
        setHistorico(res.data);
    };


    const carregarAtivos = async () => {
    const res = await api.get("/parking/ativos");
    setAtivos(res.data);
  };

  const carregarVagas = async () => {
    const res = await api.get("/parking/vagas");
    setVagas(res.data);
  };

  const criar = async () => {
    await api.post("/vehicles", {
      placa,
      cor,
      tipo
    });
    listar();
  };

  const entrada = async (id) => {
    await api.post(`/parking/entrada/${id}`);
    carregarAtivos();
    carregarVagas();
  };

    const saida = async (id) => {
        try {
            const res = await api.post(`/parking/saida/${id}`);

            const ticket = res.data;

            alert(
                `Veículo saiu!\nValor a pagar: R$ ${ticket.valor.toFixed(2)}`
            );

            carregarAtivos();
            carregarVagas();
            carregarHistorico();
        } catch (err) {
            alert("Erro ao sair veículo");
            console.error(err);
        }
    };

  const criarVaga = async () => {
    await api.post("/vagas", { numero: "A" + Math.floor(Math.random() * 100) });
    carregarVagas();
  };
  const limparVehicles = async () => {
    await api.delete("/vehicles");
    listar(); // atualiza lista
  };

  return (

      <div style={{ padding: 20 }}>
        <h1>🚗 Estacionamento</h1>

        <h2>Cadastrar Veículo</h2>
        <input placeholder="Placa" onChange={(e) => setPlaca(e.target.value)} />
        <input placeholder="Cor" onChange={(e) => setCor(e.target.value)} />

        <select onChange={(e) => setTipo(e.target.value)}>
          <option>CARRO</option>
          <option>MOTO</option>
        </select>

        <button onClick={criar}>Criar</button>
        <button onClick={criarVaga}>Criar Vaga</button>
        <button onClick={limparVehicles}>
          Limpar Veículos
        </button>

        <h2>Veículos</h2>
        {vehicles.map((v) => (
            <div key={v.id}>
              {v.placa} - {v.tipo}
              <button onClick={() => entrada(v.id)}>Entrar</button>
            </div>
        ))}

          <h2>Veículos Ativos</h2>
          {ativos.map((t) => (
              <div key={t.id}>
                  {t.vehicle.placa} - vaga {t.vaga.numero} <br />
                  Entrada: {new Date(t.dataEntrada).toLocaleString()} <br />
                  <button onClick={() => saida(t.id)}>Sair</button>
              </div>
          ))}

        <h2>Vagas Disponíveis</h2>
        {vagas.map((v) => (
            <div key={v.id}>{v.numero}</div>
        ))}

          <h2>Histórico</h2>

          {historico.map((t) => (
              <div key={t.id} style={{ marginBottom: 10 }}>
                  <strong>{t.vehicle.placa}</strong> <br />

                  Entrada: {new Date(t.dataEntrada).toLocaleString()} <br />

                  Saída: {t.dataSaida
                  ? new Date(t.dataSaida).toLocaleString()
                  : "Ainda no estacionamento"} <br />

                  Valor: {t.valor ? `R$ ${t.valor.toFixed(2)}` : "-"}
              </div>
          ))}
      </div>
  );
}

export default App;