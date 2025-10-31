package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.m;
import androidx.work.a;
import g5.l;
import h5.l0;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements u4.b<m> {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5965a = l.f("WrkMgrInitializer");

    @Override // u4.b
    @NonNull
    public final List<Class<? extends u4.b<?>>> a() {
        return Collections.emptyList();
    }

    @Override // u4.b
    @NonNull
    public final m b(@NonNull Context context) {
        l.d().a(f5965a, "Initializing WorkManager with default configuration.");
        l0.d(context, new a(new a.C0057a()));
        return l0.c(context);
    }
}
