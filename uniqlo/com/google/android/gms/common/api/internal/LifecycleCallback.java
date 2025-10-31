package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public class LifecycleCallback {

    @NonNull
    protected final i mLifecycleFragment;

    public LifecycleCallback(@NonNull i iVar) {
        this.mLifecycleFragment = iVar;
    }

    @Keep
    private static i getChimeraLifecycleFragmentImpl(h hVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    @NonNull
    public static i getFragment(@NonNull Activity activity) {
        return getFragment(new h(activity));
    }

    @NonNull
    public Activity getActivity() {
        Activity h = this.mLifecycleFragment.h();
        com.google.android.gms.common.internal.r.j(h);
        return h;
    }

    @NonNull
    public static i getFragment(@NonNull h hVar) {
        t1 t1Var;
        v1 v1Var;
        Activity activity = hVar.f8566a;
        if (activity instanceof androidx.fragment.app.v) {
            androidx.fragment.app.v vVar = (androidx.fragment.app.v) activity;
            WeakHashMap weakHashMap = v1.f8653i0;
            WeakReference weakReference = (WeakReference) weakHashMap.get(vVar);
            if (weakReference == null || (v1Var = (v1) weakReference.get()) == null) {
                try {
                    v1Var = (v1) vVar.getSupportFragmentManager().z("SupportLifecycleFragmentImpl");
                    if (v1Var == null || v1Var.u) {
                        v1Var = new v1();
                        androidx.fragment.app.h0 supportFragmentManager = vVar.getSupportFragmentManager();
                        androidx.fragment.app.a e10 = a0.a.e(supportFragmentManager, supportFragmentManager);
                        e10.d(0, v1Var, "SupportLifecycleFragmentImpl", 1);
                        e10.h();
                    }
                    weakHashMap.put(vVar, new WeakReference(v1Var));
                } catch (ClassCastException e11) {
                    throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e11);
                }
            }
            return v1Var;
        }
        if (activity instanceof Activity) {
            WeakHashMap weakHashMap2 = t1.f8640d;
            WeakReference weakReference2 = (WeakReference) weakHashMap2.get(activity);
            if (weakReference2 == null || (t1Var = (t1) weakReference2.get()) == null) {
                try {
                    t1Var = (t1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                    if (t1Var == null || t1Var.isRemoving()) {
                        t1Var = new t1();
                        activity.getFragmentManager().beginTransaction().add(t1Var, "LifecycleFragmentImpl").commitAllowingStateLoss();
                    }
                    weakHashMap2.put(activity, new WeakReference(t1Var));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e12);
                }
            }
            return t1Var;
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(@NonNull Bundle bundle) {
    }

    @NonNull
    public static i getFragment(@NonNull ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void onActivityResult(int i10, int i11, @NonNull Intent intent) {
    }

    public void dump(@NonNull String str, @NonNull FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @NonNull String[] strArr) {
    }
}
