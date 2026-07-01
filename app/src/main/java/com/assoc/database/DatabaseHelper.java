package com.assoc.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.assoc.models.*;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "association.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // ===================== MEMBERS =====================
        db.execSQL("CREATE TABLE members (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nom TEXT," +
                "prenom TEXT," +
                "telephone TEXT," +
                "email TEXT," +
                "fonction TEXT)");

        // ===================== MEETINGS =====================
        db.execSQL("CREATE TABLE meetings (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "titre TEXT," +
                "date TEXT," +
                "lieu TEXT," +
                "ordre_heure TEXT," +
                "ordre_jour TEXT)");

        // ===================== CONTRIBUTIONS =====================
        db.execSQL("CREATE TABLE contributions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "member_id INTEGER," +
                "montant REAL," +
                "date_paiement TEXT," +
                "periode TEXT," +
                "statut TEXT)");

        // ===================== ATTENDANCE =====================
        db.execSQL("CREATE TABLE attendance (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "member_id INTEGER," +
                "meeting_id INTEGER," +
                "statut TEXT)");

        // ===================== EMPRUNTS =====================
        db.execSQL("CREATE TABLE emprunts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "member_id INTEGER," +
                "montant REAL," +
                "interet REAL," +
                "montant_total REAL," +
                "date_emprunt TEXT," +
                "date_echeance TEXT," +
                "statut TEXT)");

        // ===================== REMBOURSEMENTS =====================
        db.execSQL("CREATE TABLE remboursements (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "emprunt_id INTEGER," +
                "montant REAL," +
                "date TEXT)");

        // ===================== INVESTISSEMENTS =====================
        db.execSQL("CREATE TABLE investissements (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "projet TEXT," +
                "montant REAL," +
                "rendement REAL," +
                "date TEXT)");

        // ===================== DOCUMENTS =====================
        db.execSQL("CREATE TABLE documents (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "meeting_id INTEGER," +
                "titre TEXT," +
                "type TEXT," +
                "file_path TEXT," +
                "date_creation TEXT)");

        // ===================== REPORTS =====================
        db.execSQL("CREATE TABLE reports (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "meeting_id INTEGER," +
                "contenu TEXT," +
                "resume TEXT," +
                "date_creation TEXT)");

        // ===================== CAISSE GLOBALE =====================
        db.execSQL("CREATE TABLE caisse (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "solde REAL," +
                "last_update TEXT)");

        // USERS
        db.execSQL(
                "CREATE TABLE users (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "email TEXT UNIQUE NOT NULL," +
                        "password TEXT NOT NULL" +
                        ")"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS members");
        db.execSQL("DROP TABLE IF EXISTS meetings");
        db.execSQL("DROP TABLE IF EXISTS contributions");
        db.execSQL("DROP TABLE IF EXISTS attendance");
        db.execSQL("DROP TABLE IF EXISTS emprunts");
        db.execSQL("DROP TABLE IF EXISTS remboursements");
        db.execSQL("DROP TABLE IF EXISTS investissements");
        db.execSQL("DROP TABLE IF EXISTS documents");
        db.execSQL("DROP TABLE IF EXISTS reports");
        db.execSQL("DROP TABLE IF EXISTS caisse");
        db.execSQL("DROP TABLE IF EXISTS users");

        onCreate(db);
    }

    public long insertUser(String name,
                           String email,
                           String password) {

        SQLiteDatabase db = getWritableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=?",
                new String[]{email}
        );

        if (cursor.moveToFirst()) {
            cursor.close();
            return -1;
        }

        cursor.close();

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("password", password);

        return db.insert("users", null, values);
    }

    public boolean checkUser(String email,
                             String password) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password}
        );

        boolean exists = cursor.getCount() > 0;

        cursor.close();

        return exists;
    }

    public long insertMember(Member member) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("nom", member.getNom());
        values.put("prenom", member.getPrenom());
        values.put("telephone", member.getTelephone());
        values.put("email", member.getEmail());
        values.put("fonction", member.getFonction());

        return db.insert("members", null, values);
    }

    public ArrayList<Member> getAllMembers() {

        ArrayList<Member> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM members",
                null
        );

        while (cursor.moveToNext()) {

            list.add(new Member(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5)
            ));
        }

        cursor.close();

        return list;
    }

    public Member getMemberById(int id) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM members WHERE id=?",
                new String[]{String.valueOf(id)}
        );

        Member member = null;

        if (cursor.moveToFirst()) {

            member = new Member(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5)
            );
        }

        cursor.close();

        return member;
    }

    public int updateMember(Member member) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("nom", member.getNom());
        values.put("prenom", member.getPrenom());
        values.put("telephone", member.getTelephone());
        values.put("email", member.getEmail());
        values.put("fonction", member.getFonction());

        return db.update(
                "members",
                values,
                "id=?",
                new String[]{
                        String.valueOf(member.getId())
                }
        );
    }

    public int deleteMember(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                "members",
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }

    public long insertMeeting(Meeting meeting) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("titre", meeting.getTitre());
        values.put("date", meeting.getDate());
        values.put("lieu", meeting.getLieu());
        values.put("ordre_heure", meeting.getHeure());
        values.put("ordre_jour", meeting.getOrdreJour());

        return db.insert("meetings", null, values);
    }

    public Meeting getMeetingById(int id) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM meetings WHERE id=?",
                new String[]{String.valueOf(id)}
        );

        Meeting meeting = null;

        if (cursor.moveToFirst()) {

            meeting = new Meeting(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5)
            );
        }

        cursor.close();

        return meeting;
    }

    public ArrayList<Meeting> getAllMeetings() {

        ArrayList<Meeting> meetings = new ArrayList<>();

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM meetings",
                null
        );

        if (cursor.moveToFirst()) {

            do {

                Meeting meeting = new Meeting();

                meeting.setId(
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow("id")
                        )
                );

                meeting.setTitre(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("title")
                        )
                );

                meeting.setDate(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("date")
                        )
                );

                meeting.setLieu(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow("location")
                        )
                );

                meetings.add(meeting);

            } while (cursor.moveToNext());
        }

        cursor.close();

        return meetings;
    }
//    public Cursor getAllMeetings() {
//
//        return getReadableDatabase()
//                .rawQuery(
//                        "SELECT * FROM meetings",
//                        null
//                );
//    }

    public int updateMeeting(Meeting meeting) {

        ContentValues values = new ContentValues();

        values.put("titre", meeting.getTitre());
        values.put("date", meeting.getDate());
        values.put("lieu", meeting.getLieu());
        values.put("ordre_heure", meeting.getHeure());
        values.put("ordre_jour", meeting.getOrdreJour());

        return getWritableDatabase().update(
                "meetings",
                values,
                "id=?",
                new String[]{
                        String.valueOf(meeting.getId())
                }
        );
    }
    public int deleteMeeting(int id) {

        return getWritableDatabase()
                .delete(
                        "meetings",
                        "id=?",
                        new String[]{
                                String.valueOf(id)
                        }
                );
    }

    public long insertContribution(Contribution c) {

        ContentValues values = new ContentValues();

        values.put("member_id", c.getMemberId());
        values.put("montant", c.getMontant());
        values.put("date_paiement", c.getDatePaiement());
        values.put("periode", c.getPeriode());
        values.put("statut", c.getStatut());

        return getWritableDatabase()
                .insert(
                        "contributions",
                        null,
                        values
                );
    }

    public Cursor getAllContributions() {

        return getReadableDatabase()
                .rawQuery(
                        "SELECT * FROM contributions",
                        null
                );
    }

    public long insertAttendance(Attendance a) {

        ContentValues values = new ContentValues();

        values.put("member_id", a.getMemberId());
        values.put("meeting_id", a.getMeetingId());
        values.put("statut", a.getStatut());

        return getWritableDatabase()
                .insert(
                        "attendance",
                        null,
                        values
                );
    }

    public long insertEmprunt(Emprunt e) {

        ContentValues values = new ContentValues();

        values.put("member_id", e.getMemberId());
        values.put("montant", e.getMontant());
        values.put("interet", e.getInteret());
        values.put("montant_total", e.getMontantTotal());
        values.put("date_emprunt", e.getDateEmprunt());
        values.put("date_echeance", e.getDateEcheance());
        values.put("statut", e.getStatut());

        return getWritableDatabase()
                .insert(
                        "emprunts",
                        null,
                        values
                );
    }

    public ArrayList<Emprunt> getAllEmprunts(){

        ArrayList<Emprunt> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM emprunts",
                null
        );

        while(c.moveToNext()){

            Emprunt e = new Emprunt();

            e.setId(c.getInt(0));
            e.setMemberId(c.getInt(1));
            e.setMontant(c.getDouble(2));
            e.setInteret(c.getDouble(3));
            e.setMontantTotal(c.getDouble(4));
            e.setDateEmprunt(c.getString(5));
            e.setDateEcheance(c.getString(6));
            e.setStatut(c.getString(7));

            list.add(e);
        }

        c.close();

        return list;
    }

    public int updateStatutEmprunt(int id, String statut){

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("statut", statut);

        return db.update(
                "emprunts",
                values,
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }

    public int deleteEmprunt(int id){

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                "emprunts",
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }
    public long insertRemboursement(Remboursement r) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("emprunt_id", r.getEmpruntId());
        values.put("montant", r.getMontant());
        values.put("date", r.getDate());

        return db.insert("remboursements", null, values);
    }

    public ArrayList<Remboursement> getAllRemboursements() {

        ArrayList<Remboursement> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM remboursements", null);

        while (c.moveToNext()) {

            Remboursement r = new Remboursement();

            r.setId(c.getInt(0));
            r.setEmpruntId(c.getInt(1));
            r.setMontant(c.getDouble(2));
            r.setDate(c.getString(3));

            list.add(r);
        }

        c.close();

        return list;
    }

    public int deleteRemboursement(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                "remboursements",
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }
    public long insertInvestissement(Investissement i){

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("projet", i.getProjet());
        values.put("montant", i.getMontant());
        values.put("rendement", i.getRendement());
        values.put("date", i.getDate());

        return db.insert("investissements", null, values);
    }
    public ArrayList<Investissement> getAllInvestissements(){

        ArrayList<Investissement> list = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM investissements",
                null
        );

        while(c.moveToNext()){

            Investissement i = new Investissement();

            i.setId(c.getInt(0));
            i.setProjet(c.getString(1));
            i.setMontant(c.getDouble(2));
            i.setRendement(c.getDouble(3));
            i.setDate(c.getString(4));

            list.add(i);
        }

        c.close();

        return list;
    }
    public int updateInvestissement(Investissement i){

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("projet", i.getProjet());
        values.put("montant", i.getMontant());
        values.put("rendement", i.getRendement());
        values.put("date", i.getDate());

        return db.update(
                "investissements",
                values,
                "id=?",
                new String[]{String.valueOf(i.getId())}
        );
    }
    public int deleteInvestissement(int id){

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                "investissements",
                "id=?",
                new String[]{String.valueOf(id)}
        );
    }
    public double getSoldeCaisse() {

        Cursor cursor =
                getReadableDatabase()
                        .rawQuery(
                                "SELECT solde FROM caisse LIMIT 1",
                                null
                        );

        double solde = 0;

        if (cursor.moveToFirst()) {
            solde = cursor.getDouble(0);
        }

        cursor.close();

        return solde;
    }

    public void updateSoldeCaisse(
            double nouveauSolde) {

        ContentValues values =
                new ContentValues();

        values.put(
                "solde",
                nouveauSolde
        );

        getWritableDatabase().update(
                "caisse",
                values,
                "id=1",
                null
        );
    }

    public void initCaisse() {

        SQLiteDatabase db = getWritableDatabase();

        Cursor c = db.rawQuery("SELECT COUNT(*) FROM caisse", null);

        if (c.moveToFirst()) {

            int count = c.getInt(0);

            if (count == 0) {

                ContentValues values = new ContentValues();
                values.put("solde", 0);
                values.put("last_update", "");

                db.insert("caisse", null, values);
            }
        }

        c.close();
    }

    public Caisse getCaisse() {

        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM caisse LIMIT 1", null);

        Caisse caisse = null;

        if (c.moveToFirst()) {

            caisse = new Caisse();

            caisse.setId(c.getInt(0));
            caisse.setSolde(c.getDouble(1));
            caisse.setLastUpdate(c.getString(2));
        }

        c.close();

        return caisse;
    }
    public void updateCaisse(double montant, String date) {

        SQLiteDatabase db = getWritableDatabase();

        Caisse c = getCaisse();

        if (c != null) {

            double nouveauSolde = c.getSolde() + montant;

            ContentValues values = new ContentValues();
            values.put("solde", nouveauSolde);
            values.put("last_update", date);

            db.update("caisse",
                    values,
                    "id=?",
                    new String[]{String.valueOf(c.getId())});
        }
    }
}