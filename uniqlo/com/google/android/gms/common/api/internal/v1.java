package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.google.android.gms.internal.common.zzi;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class v1 extends Fragment implements i {

    /* renamed from: i0, reason: collision with root package name */
    public static final WeakHashMap f8653i0 = new WeakHashMap();

    /* renamed from: f0, reason: collision with root package name */
    public final Map f8654f0 = Collections.synchronizedMap(new w.b());
    public int g0 = 0;

    /* renamed from: h0, reason: collision with root package name */
    public Bundle f8655h0;

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        super.I(i10, i11, intent);
        Iterator it = this.f8654f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onActivityResult(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        Bundle bundle2;
        super.K(bundle);
        this.g0 = 1;
        this.f8655h0 = bundle;
        for (Map.Entry entry : this.f8654f0.entrySet()) {
            LifecycleCallback lifecycleCallback = (LifecycleCallback) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            lifecycleCallback.onCreate(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.M = true;
        this.g0 = 5;
        Iterator it = this.f8654f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onDestroy();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        this.g0 = 3;
        Iterator it = this.f8654f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void W(Bundle bundle) {
        for (Map.Entry entry : this.f8654f0.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).onSaveInstanceState(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.M = true;
        this.g0 = 2;
        Iterator it = this.f8654f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        this.M = true;
        this.g0 = 4;
        Iterator it = this.f8654f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).onStop();
        }
    }

    @Override // com.google.android.gms.common.api.internal.i
    public final void c(String str, @NonNull LifecycleCallback lifecycleCallback) {
        Map map = this.f8654f0;
        if (!map.containsKey(str)) {
            map.put(str, lifecycleCallback);
            if (this.g0 > 0) {
                new zzi(Looper.getMainLooper()).post(new u1(this, lifecycleCallback, str));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(a0.f.i("LifecycleCallback with tag ", str, " already added to this fragment."));
    }

    @Override // com.google.android.gms.common.api.internal.i
    public final LifecycleCallback d(Class cls, String str) {
        return (LifecycleCallback) cls.cast(this.f8654f0.get(str));
    }

    @Override // com.google.android.gms.common.api.internal.i
    public final /* synthetic */ Activity h() {
        return s();
    }

    @Override // androidx.fragment.app.Fragment
    public final void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.q(str, fileDescriptor, printWriter, strArr);
        Iterator it = this.f8654f0.values().iterator();
        while (it.hasNext()) {
            ((LifecycleCallback) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }
}
