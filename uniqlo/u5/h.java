package u5;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class h implements Callable<o<c>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f32077a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32078b = null;

    public h(ByteArrayInputStream byteArrayInputStream) {
        this.f32077a = byteArrayInputStream;
    }

    @Override // java.util.concurrent.Callable
    public final o<c> call() {
        return d.b(this.f32077a, this.f32078b);
    }
}
