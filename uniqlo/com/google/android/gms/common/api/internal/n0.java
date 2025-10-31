package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class n0 implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final f f8594a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8595b;

    /* renamed from: c, reason: collision with root package name */
    public final a f8596c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8597d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8598e;

    public n0(f fVar, int i10, a aVar, long j10, long j11) {
        this.f8594a = fVar;
        this.f8595b = i10;
        this.f8596c = aVar;
        this.f8597d = j10;
        this.f8598e = j11;
    }

    public static com.google.android.gms.common.internal.f a(g0 g0Var, com.google.android.gms.common.internal.c cVar, int i10) {
        com.google.android.gms.common.internal.f telemetryConfiguration = cVar.getTelemetryConfiguration();
        if (telemetryConfiguration != null && telemetryConfiguration.f8702b) {
            boolean z10 = false;
            int[] iArr = telemetryConfiguration.f8704d;
            if (iArr == null) {
                int[] iArr2 = telemetryConfiguration.f8706f;
                if (iArr2 != null) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= iArr2.length) {
                            break;
                        }
                        if (iArr2[i11] == i10) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    }
                    if (z10) {
                        return null;
                    }
                }
            } else {
                int i12 = 0;
                while (true) {
                    if (i12 >= iArr.length) {
                        break;
                    }
                    if (iArr[i12] == i10) {
                        z10 = true;
                        break;
                    }
                    i12++;
                }
                if (!z10) {
                    return null;
                }
            }
            if (g0Var.f8564l < telemetryConfiguration.f8705e) {
                return telemetryConfiguration;
            }
            return null;
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        g0 g0Var;
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j10;
        long j11;
        int i16;
        f fVar = this.f8594a;
        if (fVar.b()) {
            com.google.android.gms.common.internal.t tVar = com.google.android.gms.common.internal.s.a().f8786a;
            if ((tVar == null || tVar.f8789b) && (g0Var = (g0) fVar.f8541r.get(this.f8596c)) != null) {
                Object obj = g0Var.f8555b;
                if (obj instanceof com.google.android.gms.common.internal.c) {
                    com.google.android.gms.common.internal.c cVar = (com.google.android.gms.common.internal.c) obj;
                    long j12 = this.f8597d;
                    boolean z11 = true;
                    if (j12 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int gCoreServiceId = cVar.getGCoreServiceId();
                    if (tVar != null) {
                        z10 &= tVar.f8790c;
                        if (cVar.hasConnectionInfo() && !cVar.isConnecting()) {
                            com.google.android.gms.common.internal.f a10 = a(g0Var, cVar, this.f8595b);
                            if (a10 != null) {
                                if (!a10.f8703c || j12 <= 0) {
                                    z11 = false;
                                }
                                i12 = a10.f8705e;
                                z10 = z11;
                            } else {
                                return;
                            }
                        } else {
                            i12 = tVar.f8792e;
                        }
                        i10 = tVar.f8791d;
                        i11 = tVar.f8788a;
                    } else {
                        i10 = 5000;
                        i11 = 0;
                        i12 = 100;
                    }
                    if (task.isSuccessful()) {
                        i15 = 0;
                        i14 = 0;
                    } else {
                        if (task.isCanceled()) {
                            i13 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof ApiException) {
                                Status status = ((ApiException) exception).getStatus();
                                i13 = status.f8490a;
                                fb.b bVar = status.f8493d;
                                if (bVar != null) {
                                    i14 = bVar.f13669b;
                                    i15 = i13;
                                }
                            } else {
                                i13 = 101;
                            }
                        }
                        i14 = -1;
                        i15 = i13;
                    }
                    if (z10) {
                        j10 = j12;
                        j11 = System.currentTimeMillis();
                        i16 = (int) (SystemClock.elapsedRealtime() - this.f8598e);
                    } else {
                        j10 = 0;
                        j11 = 0;
                        i16 = -1;
                    }
                    o0 o0Var = new o0(new com.google.android.gms.common.internal.o(this.f8595b, i15, i14, j10, j11, null, null, gCoreServiceId, i16), i11, i10, i12);
                    zau zauVar = fVar.f8544v;
                    zauVar.sendMessage(zauVar.obtainMessage(18, o0Var));
                }
            }
        }
    }
}
