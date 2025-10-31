package a8;

import com.fastretailing.data.devices.entity.Devices;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevicesDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class q<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final q<T, R> f426a = new q<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        Devices it = (Devices) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getResult();
    }
}
