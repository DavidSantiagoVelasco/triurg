
import { useState, type FormEvent } from "react";
import axios from "axios";
import api from "../services/api";
import type {
    CreateEmergencyAttentionRequest,
    EmergencyAttentionResponse,
    TriageLevel,
} from "../types/attention";

const initialForm: CreateEmergencyAttentionRequest = {
    document: "",
    name: "",
    age: 0,
    triageLevel: "LEVEL_3",
    observations: "",
    heartRate: 0,
    respiratoryRate: 0,
    bloodPressure: "",
    temperature: 0,
    oxygenSaturation: 0,
};

function RegisterAttentionPage() {
    const [form, setForm] = useState(initialForm);
    const [loading, setLoading] = useState(false);
    const [successMessage, setSuccessMessage] = useState("");
    const [errorMessage, setErrorMessage] = useState("");

    function handleChange(
        event: React.ChangeEvent<
            HTMLInputElement | HTMLSelectElement | HTMLTextAreaElement
        >
    ) {
        const { name, value } = event.target;

        setForm((previousForm) => ({
            ...previousForm,
            [name]: name === "triageLevel"
                ? value
                : name === "document" ||
                  name === "name" ||
                  name === "bloodPressure" ||
                  name === "observations"
                    ? value
                    : Number(value),
        }));
    }

    async function handleSubmit(event: FormEvent<HTMLFormElement>) {
        event.preventDefault();

        setLoading(true);
        setSuccessMessage("");
        setErrorMessage("");

        try {
            const response = await api.post<EmergencyAttentionResponse>(
                "/attentions",
                form
            );

            setSuccessMessage(
                `Atención #${response.data.id} registrada correctamente.`
            );

            setForm(initialForm);
        } catch (error) {
            if (axios.isAxiosError(error)) {
                if (error.response?.data?.message) {
                    setErrorMessage(error.response.data.message);
                } else if (error.response?.status === 400) {
                    setErrorMessage("Verifica los datos ingresados.");
                } else {
                    setErrorMessage(
                        "No fue posible registrar la atención. Inténtalo nuevamente."
                    );
                }
            } else {
                setErrorMessage("Ocurrió un error inesperado.");
            }
        } finally {
            setLoading(false);
        }
    }

    return (
        <div className="page-container">
            <div className="page-heading">
                <div>
                    <h1>Nueva atención</h1>
                    <p>
                        Registra los datos del paciente y su evaluación inicial.
                    </p>
                </div>
            </div>

            {successMessage && (
                <div className="alert alert-success">
                    {successMessage}
                </div>
            )}

            {errorMessage && (
                <div className="alert alert-error">
                    {errorMessage}
                </div>
            )}

            <form onSubmit={handleSubmit} className="attention-form">

                <section className="form-section">
                    <h2>Información del paciente</h2>

                    <div className="form-grid">
                        <div className="form-group">
                            <label htmlFor="document">
                                Número de documento
                            </label>
                            <input
                                id="document"
                                name="document"
                                value={form.document}
                                onChange={handleChange}
                                maxLength={30}
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="name">Nombre completo</label>
                            <input
                                id="name"
                                name="name"
                                value={form.name}
                                onChange={handleChange}
                                maxLength={150}
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="age">Edad</label>
                            <input
                                id="age"
                                name="age"
                                type="number"
                                min="0"
                                value={form.age}
                                onChange={handleChange}
                                required
                            />
                        </div>
                    </div>
                </section>

                <section className="form-section">
                    <h2>Clasificación de triage</h2>

                    <div className="form-group">
                        <label htmlFor="triageLevel">
                            Nivel de triage
                        </label>

                        <select
                            id="triageLevel"
                            name="triageLevel"
                            value={form.triageLevel}
                            onChange={handleChange}
                            required
                        >
                            <option value="LEVEL_1">
                                Nivel 1 - Atención inmediata
                            </option>
                            <option value="LEVEL_2">
                                Nivel 2 - 30 minutos
                            </option>
                            <option value="LEVEL_3">
                                Nivel 3 - 120 minutos
                            </option>
                            <option value="LEVEL_4">
                                Nivel 4 - 180 minutos
                            </option>
                            <option value="LEVEL_5">
                                Nivel 5 - 240 minutos
                            </option>
                        </select>
                    </div>

                    <div className="form-group">
                        <label htmlFor="observations">
                            Observaciones (opcional)
                        </label>
                        <textarea
                            id="observations"
                            name="observations"
                            value={form.observations}
                            onChange={handleChange}
                            maxLength={2000}
                            rows={3}
                        />
                    </div>
                </section>

                <section className="form-section">
                    <h2>Signos vitales</h2>
                    <p className="section-description">
                        Todos los campos de esta sección son obligatorios.
                    </p>

                    <div className="form-grid">
                        <div className="form-group">
                            <label htmlFor="heartRate">
                                Frecuencia cardíaca (lpm)
                            </label>
                            <input
                                id="heartRate"
                                name="heartRate"
                                type="number"
                                min="1"
                                value={form.heartRate}
                                onChange={handleChange}
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="respiratoryRate">
                                Frecuencia respiratoria (rpm)
                            </label>
                            <input
                                id="respiratoryRate"
                                name="respiratoryRate"
                                type="number"
                                min="1"
                                value={form.respiratoryRate}
                                onChange={handleChange}
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="bloodPressure">
                                Presión arterial (mmHg)
                            </label>
                            <input
                                id="bloodPressure"
                                name="bloodPressure"
                                placeholder="Ej. 120/80"
                                value={form.bloodPressure}
                                onChange={handleChange}
                                maxLength={15}
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="temperature">
                                Temperatura (°C)
                            </label>
                            <input
                                id="temperature"
                                name="temperature"
                                type="number"
                                min="0"
                                max="99.9"
                                step="0.1"
                                value={form.temperature}
                                onChange={handleChange}
                                required
                            />
                        </div>

                        <div className="form-group">
                            <label htmlFor="oxygenSaturation">
                                Saturación de oxígeno (%)
                            </label>
                            <input
                                id="oxygenSaturation"
                                name="oxygenSaturation"
                                type="number"
                                min="0"
                                max="100"
                                step="0.01"
                                value={form.oxygenSaturation}
                                onChange={handleChange}
                                required
                            />
                        </div>
                    </div>
                </section>

                <div className="form-actions">
                    <button
                        type="submit"
                        disabled={loading}
                        className="primary-button"
                    >
                        {loading ? "Registrando..." : "Registrar atención"}
                    </button>
                </div>

            </form>
        </div>
    );
}

export default RegisterAttentionPage;
