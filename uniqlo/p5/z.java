package p5;

import android.net.Uri;
import android.os.Build;
import g5.d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedHashSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkTypeConverters.kt */
/* loaded from: classes.dex */
public final class z {

    /* compiled from: WorkTypeConverters.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27109a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f27110b;

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f27111c;

        /* renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f27112d;

        static {
            int[] iArr = new int[g5.s.values().length];
            try {
                iArr[g5.s.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g5.s.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g5.s.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[g5.s.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[g5.s.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[g5.s.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f27109a = iArr;
            int[] iArr2 = new int[g5.a.values().length];
            try {
                iArr2[g5.a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[g5.a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f27110b = iArr2;
            int[] iArr3 = new int[g5.m.values().length];
            try {
                iArr3[g5.m.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[g5.m.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[g5.m.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[g5.m.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[g5.m.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            f27111c = iArr3;
            int[] iArr4 = new int[g5.q.values().length];
            try {
                iArr4[g5.q.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr4[g5.q.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            f27112d = iArr4;
        }
    }

    @NotNull
    public static final LinkedHashSet a(@NotNull byte[] bytes) {
        boolean z10;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bytes.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            try {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int readInt = objectInputStream.readInt();
                    for (int i10 = 0; i10 < readInt; i10++) {
                        Uri uri = Uri.parse(objectInputStream.readUTF());
                        boolean readBoolean = objectInputStream.readBoolean();
                        Intrinsics.checkNotNullExpressionValue(uri, "uri");
                        linkedHashSet.add(new d.a(readBoolean, uri));
                    }
                    Unit unit = Unit.f21786a;
                    aj.t.F(objectInputStream, null);
                } finally {
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            Unit unit2 = Unit.f21786a;
            aj.t.F(byteArrayInputStream, null);
            return linkedHashSet;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                aj.t.F(byteArrayInputStream, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public static final g5.a b(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                return g5.a.LINEAR;
            }
            throw new IllegalArgumentException(androidx.activity.b.c("Could not convert ", i10, " to BackoffPolicy"));
        }
        return g5.a.EXPONENTIAL;
    }

    @NotNull
    public static final g5.m c(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
                                return g5.m.TEMPORARILY_UNMETERED;
                            }
                            throw new IllegalArgumentException(androidx.activity.b.c("Could not convert ", i10, " to NetworkType"));
                        }
                        return g5.m.METERED;
                    }
                    return g5.m.NOT_ROAMING;
                }
                return g5.m.UNMETERED;
            }
            return g5.m.CONNECTED;
        }
        return g5.m.NOT_REQUIRED;
    }

    @NotNull
    public static final g5.q d(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                return g5.q.DROP_WORK_REQUEST;
            }
            throw new IllegalArgumentException(androidx.activity.b.c("Could not convert ", i10, " to OutOfQuotaPolicy"));
        }
        return g5.q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
    }

    @NotNull
    public static final g5.s e(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5) {
                                return g5.s.CANCELLED;
                            }
                            throw new IllegalArgumentException(androidx.activity.b.c("Could not convert ", i10, " to State"));
                        }
                        return g5.s.BLOCKED;
                    }
                    return g5.s.FAILED;
                }
                return g5.s.SUCCEEDED;
            }
            return g5.s.RUNNING;
        }
        return g5.s.ENQUEUED;
    }

    public static final int f(@NotNull g5.s state) {
        Intrinsics.checkNotNullParameter(state, "state");
        switch (a.f27109a[state.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
