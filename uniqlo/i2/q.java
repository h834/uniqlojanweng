package i2;

import ag.l0;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import d2.j;
import ea.h;
import fg.a;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import je.a;
import la.p;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements j.a, p.a, a.InterfaceC0183a, SuccessContinuation, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16852a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16853b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16854c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16855d;

    public /* synthetic */ q(int i10, Object obj, Object obj2, Object obj3) {
        this.f16852a = i10;
        this.f16853b = obj;
        this.f16854c = obj2;
        this.f16855d = obj3;
    }

    @Override // la.p.a, fq.c, ba.g
    public final Object apply(Object obj) {
        boolean z10;
        ba.c cVar;
        ba.c cVar2;
        la.p pVar = (la.p) this.f16853b;
        List list = (List) this.f16854c;
        ea.s sVar = (ea.s) this.f16855d;
        Cursor cursor = (Cursor) obj;
        ba.c cVar3 = la.p.f22380f;
        pVar.getClass();
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            h.a aVar = new h.a();
            aVar.f12659f = new HashMap();
            aVar.d(cursor.getString(1));
            aVar.f12657d = Long.valueOf(cursor.getLong(2));
            aVar.f12658e = Long.valueOf(cursor.getLong(3));
            if (z10) {
                String string = cursor.getString(4);
                if (string == null) {
                    cVar2 = la.p.f22380f;
                } else {
                    cVar2 = new ba.c(string);
                }
                aVar.c(new ea.m(cVar2, cursor.getBlob(5)));
            } else {
                String string2 = cursor.getString(4);
                if (string2 == null) {
                    cVar = la.p.f22380f;
                } else {
                    cVar = new ba.c(string2);
                }
                aVar.c(new ea.m(cVar, (byte[]) la.p.n0(pVar.d0().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num"), new a2.c(13))));
            }
            if (!cursor.isNull(6)) {
                aVar.f12655b = Integer.valueOf(cursor.getInt(6));
            }
            if (!cursor.isNull(8)) {
                aVar.f12660g = Integer.valueOf(cursor.getInt(8));
            }
            if (!cursor.isNull(9)) {
                aVar.h = cursor.getString(9);
            }
            if (!cursor.isNull(10)) {
                aVar.f12661i = cursor.getBlob(10);
            }
            if (!cursor.isNull(11)) {
                aVar.f12662j = cursor.getBlob(11);
            }
            list.add(new la.b(j10, sVar, aVar.b()));
        }
        return null;
    }

    @Override // fg.a.InterfaceC0183a
    public final void f(fg.b bVar) {
        l0.a aVar = (l0.a) this.f16853b;
        String str = (String) this.f16854c;
        a.b bVar2 = (a.b) this.f16855d;
        if (aVar.f920b != l0.a.f918c) {
            a.InterfaceC0258a e10 = ((je.a) bVar.get()).e(str, bVar2);
            aVar.f920b = e10;
            synchronized (aVar) {
                if (!aVar.f919a.isEmpty()) {
                    e10.a(aVar.f919a);
                    aVar.f919a = new HashSet();
                }
            }
        }
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16852a) {
            case 0:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).getClass();
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        com.google.firebase.remoteconfig.internal.d dVar = (com.google.firebase.remoteconfig.internal.d) this.f16853b;
        Task task2 = (Task) this.f16854c;
        Task task3 = (Task) this.f16855d;
        int[] iArr = com.google.firebase.remoteconfig.internal.d.f10164p;
        dVar.getClass();
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", task2.getException()));
        }
        if (!task3.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", task3.getException()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) dVar.c().openConnection();
            dVar.i(httpURLConnection, (String) task3.getResult(), ((gg.f) task2.getResult()).a());
            return Tasks.forResult(httpURLConnection);
        } catch (IOException e10) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e10));
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        com.google.firebase.messaging.c0 c0Var;
        String str;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f16853b;
        String str2 = (String) this.f16854c;
        c0.a aVar = (c0.a) this.f16855d;
        String str3 = (String) obj;
        Context context = firebaseMessaging.f9933c;
        synchronized (FirebaseMessaging.class) {
            if (FirebaseMessaging.f9928l == null) {
                FirebaseMessaging.f9928l = new com.google.firebase.messaging.c0(context);
            }
            c0Var = FirebaseMessaging.f9928l;
        }
        fe.f fVar = firebaseMessaging.f9931a;
        fVar.a();
        String f10 = "[DEFAULT]".equals(fVar.f13783b) ? "" : fVar.f();
        com.google.firebase.messaging.q qVar = firebaseMessaging.f9938i;
        synchronized (qVar) {
            if (qVar.f10055b == null) {
                qVar.d();
            }
            str = qVar.f10055b;
        }
        synchronized (c0Var) {
            String a10 = c0.a.a(System.currentTimeMillis(), str3, str);
            if (a10 != null) {
                SharedPreferences.Editor edit = c0Var.f9973a.edit();
                edit.putString(f10 + "|T|" + str2 + "|*", a10);
                edit.commit();
            }
        }
        if (aVar == null || !str3.equals(aVar.f9975a)) {
            fe.f fVar2 = firebaseMessaging.f9931a;
            fVar2.a();
            if ("[DEFAULT]".equals(fVar2.f13783b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    StringBuilder sb2 = new StringBuilder("Invoking onNewToken for app: ");
                    fVar2.a();
                    sb2.append(fVar2.f13783b);
                    Log.d("FirebaseMessaging", sb2.toString());
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str3);
                new com.google.firebase.messaging.k(firebaseMessaging.f9933c).b(intent);
            }
        }
        return Tasks.forResult(str3);
    }
}
