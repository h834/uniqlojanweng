package com.google.firebase.auth;

import com.google.firebase.auth.FirebaseAuth;
import java.util.Iterator;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f9862a;

    public c(FirebaseAuth firebaseAuth, kg.b bVar) {
        this.f9862a = firebaseAuth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FirebaseAuth firebaseAuth = this.f9862a;
        Iterator it = firebaseAuth.f9832c.iterator();
        while (it.hasNext()) {
            ((qe.a) it.next()).a();
        }
        Iterator it2 = firebaseAuth.f9831b.iterator();
        while (it2.hasNext()) {
            ((FirebaseAuth.b) it2.next()).a();
        }
    }
}
