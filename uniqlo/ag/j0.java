package ag;

import android.app.Application;
import com.google.protobuf.InvalidProtocolBufferException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.Callable;

/* compiled from: ProtoStorageClient.java */
/* loaded from: classes2.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Application f906a;

    /* renamed from: b, reason: collision with root package name */
    public final String f907b;

    public j0(Application application, String str) {
        this.f906a = application;
        this.f907b = str;
    }

    public final mq.i a(final com.google.protobuf.v0 v0Var) {
        return new mq.i(new Callable() { // from class: ag.i0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                j0 j0Var = j0.this;
                com.google.protobuf.v0 v0Var2 = v0Var;
                synchronized (j0Var) {
                    try {
                        FileInputStream openFileInput = j0Var.f906a.openFileInput(j0Var.f907b);
                        try {
                            com.google.protobuf.a aVar = (com.google.protobuf.a) v0Var2.b(openFileInput);
                            if (openFileInput != null) {
                                openFileInput.close();
                            }
                            return aVar;
                        } catch (Throwable th2) {
                            if (openFileInput != null) {
                                try {
                                    openFileInput.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    } catch (InvalidProtocolBufferException | FileNotFoundException e10) {
                        mp.t.E("Recoverable exception while reading cache: " + e10.getMessage());
                        return null;
                    }
                }
            }
        });
    }
}
