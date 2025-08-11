package detectiveagency.entities;

import detectiveagency.abstracts.AbstractDetective;
import detectiveagency.patterns.observer.CaseObserver;

import java.util.ArrayList;
import java.util.List;

public class Case {

        private String caseName;
        private int caseId;
        private String caseDescription;
        private String caseDateOpen;
        private AbstractDetective assignedDetective;
        private Client client;
        private List<Evidence> evidenceList;
        private List<CaseObserver> observers = new ArrayList<>();
        private String status;

        public Case(int caseId, String caseName, String caseDescription, String caseDateOpen,
                    AbstractDetective assignedDetective, Client client) {
                this.caseId = caseId;
                this.caseName = caseName;
                this.caseDescription = caseDescription;
                this.caseDateOpen = caseDateOpen;
                this.assignedDetective = assignedDetective;
                this.client = client;
                this.evidenceList = new ArrayList<>();
                this.observers = new ArrayList<>();
                this.status = "открыто";

                // Подписываем клиента на уведомления
                this.addObserver(client);
        }

        public void addObserver(CaseObserver observer) {
                observers.add(observer);
        }

        public void notifyObservers() {
                for (CaseObserver observer : observers) {
                        observer.update(this);
                }
        }

        public void addEvidence(Evidence evidence) {
                evidenceList.add(evidence);
        }

        public List<Evidence> getEvidenceList() {
                return evidenceList;
        }

        public void setEvidenceList(List<Evidence> evidenceList) {
                this.evidenceList = evidenceList;
        }

        public Client getClient() {
                return client;
        }

        public void setClient(Client client) {
                this.client = client;
        }

        public AbstractDetective getAssignedDetective() {
                return assignedDetective;
        }

        public void setAssignedDetective(AbstractDetective assignedDetective) {
                this.assignedDetective = assignedDetective;
        }

        public String getCaseDateOpen() {
                return caseDateOpen;
        }

        public void setCaseDateOpen(String caseDateOpen) {
                this.caseDateOpen = caseDateOpen;
        }

        public String getCaseDescription() {
                return caseDescription;
        }

        public void setCaseDescription(String caseDescription) {
                this.caseDescription = caseDescription;
        }

        public int getCaseId() {
                return caseId;
        }

        public void setCaseId(int caseId) {
                this.caseId = caseId;
        }

        public String getCaseName() {
                return caseName;
        }

        public void setCaseName(String caseName) {
                this.caseName = caseName;
        }

        public String getStatus() {
                return status;
        }

        public void setStatus(String status) {
                this.status = status;
                notifyObservers();
        }

}
