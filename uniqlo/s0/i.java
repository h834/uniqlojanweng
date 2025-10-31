package s0;

import android.content.Context;
import java.util.concurrent.Callable;
import s0.k;

/* compiled from: FontRequestWorker.java */
/* loaded from: classes.dex */
public final class i implements Callable<k.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f30248a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f30249b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f30250c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30251d;

    public i(String str, Context context, f fVar, int i10) {
        this.f30248a = str;
        this.f30249b = context;
        this.f30250c = fVar;
        this.f30251d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() {
        try {
            return k.a(this.f30248a, this.f30249b, this.f30250c, this.f30251d);
        } catch (Throwable unused) {
            return new k.a(-3);
        }
    }
}
