package dn;

import com.fastretailing.data.preferences.entity.VideoSetting;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoConnectionController.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final g f12149c = new g();

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public VideoSetting f12150a = VideoSetting.Companion.getDEFAULT();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public f f12151b = new f(false, false);

    /* compiled from: VideoConnectionController.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static boolean a() {
            g gVar = g.f12149c;
            int i10 = b.f12152a[gVar.f12150a.ordinal()];
            if (i10 == 1) {
                return true;
            }
            if (i10 != 2) {
                if (i10 == 3) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            }
            return gVar.f12151b.f12147a;
        }

        public static boolean b(@NotNull f status) {
            Intrinsics.checkNotNullParameter(status, "status");
            g gVar = g.f12149c;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(status, "status");
            gVar.f12151b = status;
            return a();
        }
    }

    /* compiled from: VideoConnectionController.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12152a;

        static {
            int[] iArr = new int[VideoSetting.values().length];
            try {
                iArr[VideoSetting.PLAY_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoSetting.PLAY_WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VideoSetting.PLAY_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12152a = iArr;
        }
    }
}
