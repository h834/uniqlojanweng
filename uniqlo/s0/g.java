package s0;

import android.content.Context;
import java.util.concurrent.Callable;
import s0.k;

/* compiled from: FontRequestWorker.java */
/* loaded from: classes.dex */
public final class g implements Callable<k.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f30243a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f30244b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f30245c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30246d;

    public g(String str, Context context, f fVar, int i10) {
        this.f30243a = str;
        this.f30244b = context;
        this.f30245c = fVar;
        this.f30246d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final k.a call() {
        return k.a(this.f30243a, this.f30244b, this.f30245c, this.f30246d);
    }
}
