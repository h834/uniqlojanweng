package s0;

import android.os.Handler;
import androidx.annotation.NonNull;
import m0.e;
import mp.t;
import s0.k;

/* compiled from: CallbackWithHandler.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final t f30234a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f30235b;

    public c(@NonNull e.a aVar, @NonNull Handler handler) {
        this.f30234a = aVar;
        this.f30235b = handler;
    }

    public final void a(@NonNull k.a aVar) {
        boolean z10;
        int i10 = aVar.f30258b;
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Handler handler = this.f30235b;
        t tVar = this.f30234a;
        if (z10) {
            handler.post(new a(tVar, aVar.f30257a));
        } else {
            handler.post(new b(tVar, i10));
        }
    }
}
