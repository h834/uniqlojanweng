package u5;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class f implements Callable<o<c>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f32071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32072b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32073c;

    public f(Context context, String str, String str2) {
        this.f32071a = context;
        this.f32072b = str;
        this.f32073c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final o<c> call() {
        o<c> b9;
        String str = this.f32072b;
        try {
            boolean endsWith = str.endsWith(".zip");
            Context context = this.f32071a;
            String str2 = this.f32073c;
            if (endsWith) {
                b9 = d.d(new ZipInputStream(context.getAssets().open(str)), str2);
            } else {
                b9 = d.b(context.getAssets().open(str), str2);
            }
            return b9;
        } catch (IOException e10) {
            return new o<>(e10);
        }
    }
}
