package n6;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.fido.zzp;
import com.google.android.gms.internal.fido.zzs;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.HashMap;
import yb.c5;

/* compiled from: Jobs.java */
/* loaded from: classes.dex */
public final class s implements com.google.android.gms.common.api.internal.p {

    /* renamed from: a, reason: collision with root package name */
    public Object f24248a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f24249b;

    public /* synthetic */ s(Object obj, Object obj2) {
        this.f24248a = obj;
        this.f24249b = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s a(Context context) {
        Throwable e10;
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException e11) {
                e10 = e11;
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e12) {
            e10 = e12;
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new s(fileChannel, fileLock);
        } catch (IOException e13) {
            e10 = e13;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e10);
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused2) {
                }
            }
            return null;
        } catch (Error e14) {
            e10 = e14;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e10);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        } catch (OverlappingFileLockException e15) {
            e10 = e15;
            Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e10);
            if (fileLock != null) {
            }
            if (fileChannel != null) {
            }
            return null;
        }
    }

    public static sh.m c(sh.m mVar, float f10, float f11) {
        float f12;
        float f13;
        float f14 = mVar.f30824a;
        if (f14 < f10) {
            f12 = f14 - 1.0f;
        } else {
            f12 = f14 + 1.0f;
        }
        float f15 = mVar.f30825b;
        if (f15 < f11) {
            f13 = f15 - 1.0f;
        } else {
            f13 = f15 + 1.0f;
        }
        return new sh.m(f12, f13);
    }

    public static sh.m e(sh.m mVar, sh.m mVar2, int i10) {
        float f10 = mVar2.f30824a;
        float f11 = mVar.f30824a;
        float f12 = i10 + 1;
        float f13 = mVar2.f30825b;
        float f14 = mVar.f30825b;
        return new sh.m(f11 + ((f10 - f11) / f12), f14 + ((f13 - f14) / f12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.p
    public final void accept(Object obj, Object obj2) {
        com.google.android.gms.fido.fido2.api.common.d dVar = (com.google.android.gms.fido.fido2.api.common.d) this.f24249b;
        ((zzs) ((zzp) obj).getService()).zzc(new sb.b((TaskCompletionSource) obj2), dVar);
    }

    public final boolean b(sh.m mVar) {
        float f10 = mVar.f30824a;
        if (f10 >= 0.0f) {
            zh.b bVar = (zh.b) this.f24248a;
            if (f10 < bVar.f38384a) {
                float f11 = mVar.f30825b;
                if (f11 > 0.0f && f11 < bVar.f38385b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void d() {
        try {
            ((FileLock) this.f24249b).release();
            ((FileChannel) this.f24248a).close();
        } catch (IOException e10) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e10);
        }
    }

    public final int f(sh.m mVar, sh.m mVar2) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = (int) mVar.f30824a;
        int i16 = (int) mVar.f30825b;
        int i17 = (int) mVar2.f30824a;
        int i18 = (int) mVar2.f30825b;
        int i19 = 0;
        int i20 = 1;
        if (Math.abs(i18 - i16) > Math.abs(i17 - i15)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i15 = i16;
            i16 = i15;
            i17 = i18;
            i18 = i17;
        }
        int abs = Math.abs(i17 - i15);
        int abs2 = Math.abs(i18 - i16);
        int i21 = (-abs) / 2;
        if (i16 < i18) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        if (i15 >= i17) {
            i20 = -1;
        }
        zh.b bVar = (zh.b) this.f24248a;
        if (z10) {
            i11 = i16;
        } else {
            i11 = i15;
        }
        if (z10) {
            i12 = i15;
        } else {
            i12 = i16;
        }
        boolean c10 = bVar.c(i11, i12);
        while (i15 != i17) {
            zh.b bVar2 = (zh.b) this.f24248a;
            if (z10) {
                i13 = i16;
            } else {
                i13 = i15;
            }
            if (z10) {
                i14 = i15;
            } else {
                i14 = i16;
            }
            boolean c11 = bVar2.c(i13, i14);
            if (c11 != c10) {
                i19++;
                c10 = c11;
            }
            i21 += abs2;
            if (i21 > 0) {
                if (i16 == i18) {
                    break;
                }
                i16 += i10;
                i21 -= abs;
            }
            i15 += i20;
        }
        return i19;
    }

    public /* synthetic */ s(c5 c5Var) {
        this.f24249b = c5Var;
    }

    public s(int i10) {
        if (i10 != 5) {
            this.f24248a = new HashMap();
            this.f24249b = new HashMap();
        } else {
            this.f24248a = new int[4];
            this.f24249b = new StringBuilder();
        }
    }

    public /* synthetic */ s(zh.b bVar) {
        this.f24248a = bVar;
        this.f24249b = new ai.a(bVar);
    }
}
