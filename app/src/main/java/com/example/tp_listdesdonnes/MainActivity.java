package com.example.tp_listdesdonnes;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.appcompat.app.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;
public class MainActivity extends AppCompatActivity {
    EditText edtNom, edtGsm, etRecherche;
    Button btnAjouter, btnRecherche;
    ListView listViewContacts;
    ContactDAO dao;
    private List<Contact> contacts;
    private Contact contactSelectionne = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        edtNom = findViewById(R.id.edtNom);
        edtGsm = findViewById(R.id.edtGsm);
        etRecherche = findViewById(R.id.etRecherche);
        btnAjouter = findViewById(R.id.btnAjouter);
        btnRecherche = findViewById(R.id.btnRecherche);
        listViewContacts = findViewById(R.id.listViewContacts);
        dao = new ContactDAO(this);
        btnAjouter.setOnClickListener(v -> {
            String nom = edtNom.getText().toString();
            String gsm = edtGsm.getText().toString();
            if (contactSelectionne == null) {
                Contact contact = new Contact();
                contact.setNom(nom);
                contact.setGsm(gsm);
                dao.ajouterContact(contact);
                Toast.makeText(this, "Contact ajouté", Toast.LENGTH_SHORT).show();
            } else {
                contactSelectionne.setNom(nom);
                contactSelectionne.setGsm(gsm);
                dao.modifierContact(contactSelectionne);
                Toast.makeText(this, "Contact modifié", Toast.LENGTH_SHORT).show();
                contactSelectionne = null;
                btnAjouter.setText("Ajouter");
            }
            edtNom.setText("");
            edtGsm.setText("");
            afficherContacts();
        });
        btnRecherche.setOnClickListener(v -> {
                String motCle = etRecherche.getText().toString().trim();
                List<Contact> resultats = dao.rechercher(motCle);
                List<HashMap<String, String>> data = new ArrayList<>();
                for (Contact c : resultats) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("nom", c.getNom());
                    map.put("gsm", c.getGsm());
                    data.add(map);
                }
                String[] from = {"nom", "gsm"};
                int[] to = {R.id.nomContact, R.id.gsmContact};
                SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.item_contact,
                        from, to);
                listViewContacts.setAdapter(adapter);
                });
        afficherContacts();
        listViewContacts.setOnItemClickListener((parent, view, position,
                                                 id) -> {
            contactSelectionne = contacts.get(position); // `contacts` est déjà dans ton code
            edtNom.setText(contactSelectionne.getNom());
            edtGsm.setText(contactSelectionne.getGsm());
            btnAjouter.setText("Modifier");
        });
        listViewContacts.setOnItemLongClickListener((parent, view, position,
                                                     id) -> {
            contactSelectionne = contacts.get(position);
            dao.supprimerContact(contactSelectionne.getId());
            Toast.makeText(this, "Contact supprimé", Toast.LENGTH_SHORT).show();
            afficherContacts();
            return true;
        });
    }
    private void afficherContacts() {
        contacts = dao.getAllContacts();
        List<HashMap<String, String>> data = new ArrayList<>();
        for (Contact c : contacts) {
            HashMap<String, String> map = new HashMap<>();
            map.put("nom", c.getNom());
            map.put("gsm", c.getGsm());
            data.add(map);
        }
        String[] from = {"nom", "gsm"};
        int[] to = {R.id.nomContact, R.id.gsmContact};
        SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.item_contact, from, to);
        listViewContacts.setAdapter(adapter);
    }
}