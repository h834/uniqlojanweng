package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.profileinstaller.c;
import d2.i;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import l4.f;

/* compiled from: DeviceProfileWriter.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final Executor f5420a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final c.InterfaceC0054c f5421b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f5422c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final File f5423d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final String f5424e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5425f = false;

    /* renamed from: g, reason: collision with root package name */
    public l4.a[] f5426g;
    public byte[] h;

    public b(@NonNull AssetManager assetManager, @NonNull Executor executor, @NonNull c.InterfaceC0054c interfaceC0054c, @NonNull String str, @NonNull File file) {
        byte[] bArr;
        this.f5420a = executor;
        this.f5421b = interfaceC0054c;
        this.f5424e = str;
        this.f5423d = file;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 33) {
            switch (i10) {
                case 28:
                case 29:
                case 30:
                    bArr = f.f22167b;
                    break;
                case 31:
                case 32:
                case 33:
                    bArr = f.f22166a;
                    break;
            }
            this.f5422c = bArr;
        }
        bArr = null;
        this.f5422c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e10) {
            String message = e10.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f5421b.a();
            }
            return null;
        }
    }

    public final void b(int i10, Serializable serializable) {
        this.f5420a.execute(new i(this, i10, 1, serializable));
    }
}
