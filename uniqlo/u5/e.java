package u5;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class e implements Callable<o<c>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f32068a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f32069b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f32070c;

    public e(Context context, String str, String str2) {
        this.f32068a = context;
        this.f32069b = str;
        this.f32070c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o<c> call() {
        u0.c cVar;
        o<c> b9;
        File file;
        d6.a aVar;
        d6.c cVar2 = new d6.c(this.f32068a, this.f32069b, this.f32070c);
        d6.b bVar = (d6.b) cVar2.f11749c;
        c cVar3 = null;
        if (bVar != null) {
            String str = (String) cVar2.f11748b;
            try {
                File b10 = bVar.b();
                aVar = d6.a.JSON;
                file = new File(b10, d6.b.a(str, aVar, false));
                if (!file.exists()) {
                    file = new File(bVar.b(), d6.b.a(str, d6.a.ZIP, false));
                    if (!file.exists()) {
                        file = null;
                    }
                }
            } catch (FileNotFoundException unused) {
            }
            if (file != null) {
                FileInputStream fileInputStream = new FileInputStream(file);
                if (file.getAbsolutePath().endsWith(".zip")) {
                    aVar = d6.a.ZIP;
                }
                file.getAbsolutePath();
                g6.c.a();
                cVar = new u0.c(aVar, fileInputStream);
                if (cVar != null) {
                }
            } else {
                cVar = null;
                if (cVar != null) {
                    d6.a aVar2 = (d6.a) cVar.f31955a;
                    InputStream inputStream = (InputStream) cVar.f31956b;
                    if (aVar2 == d6.a.ZIP) {
                        b9 = d.d(new ZipInputStream(inputStream), str);
                    } else {
                        b9 = d.b(inputStream, str);
                    }
                    c cVar4 = b9.f32152a;
                    if (cVar4 != null) {
                        cVar3 = cVar4;
                    }
                }
            }
        }
        if (cVar3 != null) {
            return new o<>(cVar3);
        }
        g6.c.a();
        try {
            return cVar2.a();
        } catch (IOException e10) {
            return new o<>(e10);
        }
    }
}
