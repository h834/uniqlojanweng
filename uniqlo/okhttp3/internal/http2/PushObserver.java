package okhttp3.internal.http2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushObserver.kt */
@Metadata
/* loaded from: classes2.dex */
public interface PushObserver {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final PushObserver f26549a;

    /* compiled from: PushObserver.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f26550a = 0;

        /* compiled from: PushObserver.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class PushObserverCancel implements PushObserver {
        }

        static {
            new Companion();
        }

        private Companion() {
        }
    }

    static {
        int i10 = Companion.f26550a;
        f26549a = new Companion.PushObserverCancel();
    }
}
