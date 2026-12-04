export type TriageLevel =
    | "LEVEL_1"
    | "LEVEL_2"
    | "LEVEL_3"
    | "LEVEL_4"
    | "LEVEL_5";

export interface CreateEmergencyAttentionRequest {
    document: string;
    name: string;
    age: number;
    triageLevel: TriageLevel;
    observations: string;
    heartRate: number;
    respiratoryRate: number;
    bloodPressure: string;
    temperature: number;
    oxygenSaturation: number;
}

export type AttentionStatus =
    | "WAITING"
    | "IN_CARE"
    | "DISCHARGED"
    | "LEFT_WITHOUT_CARE";

export interface EmergencyAttentionResponse {
    id: number;
    patientDocument: string;
    patientName: string;
    age: number;
    arrivalTime: string;
    triageLevel: TriageLevel;
    status: AttentionStatus;
    observations: string | null;
    heartRate: number;
    respiratoryRate: number;
    bloodPressure: string;
    temperature: number;
    oxygenSaturation: number;
}