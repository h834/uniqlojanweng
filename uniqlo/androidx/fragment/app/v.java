package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;
import androidx.lifecycle.k;
import h0.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;
import q4.c;

/* compiled from: FragmentActivity.java */
/* loaded from: classes.dex */
public class v extends androidx.activity.k implements a.d {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final androidx.lifecycle.t mFragmentLifecycleRegistry;
    final y mFragments;
    boolean mResumed;
    boolean mStopped;

    /* compiled from: FragmentActivity.java */
    /* loaded from: classes.dex */
    public class a extends a0<v> implements j0.c, j0.d, h0.s, h0.t, androidx.lifecycle.u0, androidx.activity.y, f.h, q4.e, l0, v0.h {
        public a() {
            super(v.this);
        }

        @Override // v0.h
        public final void addMenuProvider(@NonNull v0.m mVar) {
            v.this.addMenuProvider(mVar);
        }

        @Override // j0.c
        public final void addOnConfigurationChangedListener(@NonNull u0.a<Configuration> aVar) {
            v.this.addOnConfigurationChangedListener(aVar);
        }

        @Override // h0.s
        public final void addOnMultiWindowModeChangedListener(@NonNull u0.a<h0.g> aVar) {
            v.this.addOnMultiWindowModeChangedListener(aVar);
        }

        @Override // h0.t
        public final void addOnPictureInPictureModeChangedListener(@NonNull u0.a<h0.v> aVar) {
            v.this.addOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // j0.d
        public final void addOnTrimMemoryListener(@NonNull u0.a<Integer> aVar) {
            v.this.addOnTrimMemoryListener(aVar);
        }

        @Override // androidx.fragment.app.l0
        public final void b(@NonNull Fragment fragment) {
            v.this.onAttachFragment(fragment);
        }

        @Override // androidx.fragment.app.x
        public final View e(int i10) {
            return v.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.x
        public final boolean f() {
            Window window = v.this.getWindow();
            if (window != null && window.peekDecorView() != null) {
                return true;
            }
            return false;
        }

        @Override // androidx.fragment.app.a0
        public final void g(@NonNull PrintWriter printWriter, String[] strArr) {
            v.this.dump("  ", null, printWriter, strArr);
        }

        @Override // f.h
        @NonNull
        public final f.g getActivityResultRegistry() {
            return v.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.r
        @NonNull
        public final androidx.lifecycle.k getLifecycle() {
            return v.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.y
        @NonNull
        public final androidx.activity.w getOnBackPressedDispatcher() {
            return v.this.getOnBackPressedDispatcher();
        }

        @Override // q4.e
        @NonNull
        public final q4.c getSavedStateRegistry() {
            return v.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.u0
        @NonNull
        public final androidx.lifecycle.t0 getViewModelStore() {
            return v.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.a0
        public final v h() {
            return v.this;
        }

        @Override // androidx.fragment.app.a0
        @NonNull
        public final LayoutInflater i() {
            v vVar = v.this;
            return vVar.getLayoutInflater().cloneInContext(vVar);
        }

        @Override // androidx.fragment.app.a0
        public final boolean j(@NonNull String str) {
            int i10 = h0.a.f14990a;
            if (!r0.a.a() && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return false;
            }
            return a.c.c(v.this, str);
        }

        @Override // androidx.fragment.app.a0
        public final void k() {
            v.this.invalidateOptionsMenu();
        }

        @Override // v0.h
        public final void removeMenuProvider(@NonNull v0.m mVar) {
            v.this.removeMenuProvider(mVar);
        }

        @Override // j0.c
        public final void removeOnConfigurationChangedListener(@NonNull u0.a<Configuration> aVar) {
            v.this.removeOnConfigurationChangedListener(aVar);
        }

        @Override // h0.s
        public final void removeOnMultiWindowModeChangedListener(@NonNull u0.a<h0.g> aVar) {
            v.this.removeOnMultiWindowModeChangedListener(aVar);
        }

        @Override // h0.t
        public final void removeOnPictureInPictureModeChangedListener(@NonNull u0.a<h0.v> aVar) {
            v.this.removeOnPictureInPictureModeChangedListener(aVar);
        }

        @Override // j0.d
        public final void removeOnTrimMemoryListener(@NonNull u0.a<Integer> aVar) {
            v.this.removeOnTrimMemoryListener(aVar);
        }
    }

    public v() {
        this.mFragments = new y(new a());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.t(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new c.b() { // from class: androidx.fragment.app.r
            @Override // q4.c.b
            public final Bundle a() {
                Bundle lambda$init$0;
                lambda$init$0 = v.this.lambda$init$0();
                return lambda$init$0;
            }
        });
        int i10 = 0;
        addOnConfigurationChangedListener(new s(this, i10));
        addOnNewIntentListener(new t(this, i10));
        addOnContextAvailableListener(new e.b() { // from class: androidx.fragment.app.u
            @Override // e.b
            public final void a(Context context) {
                v.this.lambda$init$3(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$init$0() {
        markFragmentsCreated();
        this.mFragmentLifecycleRegistry.f(k.a.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(Configuration configuration) {
        this.mFragments.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(Intent intent) {
        this.mFragments.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$init$3(Context context) {
        a0<?> a0Var = this.mFragments.f3604a;
        a0Var.f3341d.b(a0Var, a0Var, null);
    }

    private static boolean markState(h0 h0Var, k.b bVar) {
        v h;
        boolean z10 = false;
        for (Fragment fragment : h0Var.E()) {
            if (fragment != null) {
                a0<?> a0Var = fragment.B;
                if (a0Var == null) {
                    h = null;
                } else {
                    h = a0Var.h();
                }
                if (h != null) {
                    z10 |= markState(fragment.t(), bVar);
                }
                a1 a1Var = fragment.X;
                if (a1Var != null) {
                    a1Var.b();
                    if (a1Var.f3345d.f3764d.isAtLeast(k.b.STARTED)) {
                        fragment.X.f3345d.h(bVar);
                        z10 = true;
                    }
                }
                if (fragment.W.f3764d.isAtLeast(k.b.STARTED)) {
                    fragment.W.h(bVar);
                    z10 = true;
                }
            }
        }
        return z10;
    }

    public final View dispatchFragmentsOnCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.mFragments.f3604a.f3341d.f3423f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (!shouldDumpInternalState(strArr)) {
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            x1.a.a(this).b(str2, printWriter);
        }
        this.mFragments.f3604a.f3341d.r(str, fileDescriptor, printWriter, strArr);
    }

    @NonNull
    public h0 getSupportFragmentManager() {
        return this.mFragments.f3604a.f3341d;
    }

    @NonNull
    @Deprecated
    public x1.a getSupportLoaderManager() {
        return x1.a.a(this);
    }

    public void markFragmentsCreated() {
        do {
        } while (markState(getSupportFragmentManager(), k.b.CREATED));
    }

    @Override // androidx.activity.k, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.f(k.a.ON_CREATE);
        i0 i0Var = this.mFragments.f3604a.f3341d;
        i0Var.F = false;
        i0Var.G = false;
        i0Var.M.f3486q = false;
        i0Var.p(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f3604a.f3341d.j();
        this.mFragmentLifecycleRegistry.f(k.a.ON_DESTROY);
    }

    @Override // androidx.activity.k, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.f3604a.f3341d.h();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f3604a.f3341d.p(5);
        this.mFragmentLifecycleRegistry.f(k.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.k, android.app.Activity
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f3604a.f3341d.u(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.f(k.a.ON_RESUME);
        i0 i0Var = this.mFragments.f3604a.f3341d;
        i0Var.F = false;
        i0Var.G = false;
        i0Var.M.f3486q = false;
        i0Var.p(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            i0 i0Var = this.mFragments.f3604a.f3341d;
            i0Var.F = false;
            i0Var.G = false;
            i0Var.M.f3486q = false;
            i0Var.p(4);
        }
        this.mFragments.f3604a.f3341d.u(true);
        this.mFragmentLifecycleRegistry.f(k.a.ON_START);
        i0 i0Var2 = this.mFragments.f3604a.f3341d;
        i0Var2.F = false;
        i0Var2.G = false;
        i0Var2.M.f3486q = false;
        i0Var2.p(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        i0 i0Var = this.mFragments.f3604a.f3341d;
        i0Var.G = true;
        i0Var.M.f3486q = true;
        i0Var.p(4);
        this.mFragmentLifecycleRegistry.f(k.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(h0.x xVar) {
        int i10 = h0.a.f14990a;
        a.b.c(this, null);
    }

    public void setExitSharedElementCallback(h0.x xVar) {
        int i10 = h0.a.f14990a;
        a.b.d(this, null);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(@NonNull Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        Intent intent2 = intent;
        if (i10 == -1) {
            int i14 = h0.a.f14990a;
            a.C0205a.c(this, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (fragment.B != null) {
            if (h0.H(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + " received the following in startIntentSenderForResult() requestCode: " + i10 + " IntentSender: " + intentSender + " fillInIntent: " + intent2 + " options: " + bundle);
            }
            h0 w10 = fragment.w();
            if (w10.B != null) {
                if (bundle != null) {
                    if (intent2 == null) {
                        intent2 = new Intent();
                        intent2.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
                    }
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
                    }
                    intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
                }
                Intrinsics.checkNotNullParameter(intentSender, "intentSender");
                f.i iVar = new f.i(intentSender, intent2, i11, i12);
                w10.D.addLast(new h0.n(fragment.f3301f, i10));
                if (h0.H(2)) {
                    Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
                }
                w10.B.a(iVar);
                return;
            }
            a0<?> a0Var = w10.u;
            if (i10 == -1) {
                Activity activity = a0Var.f3338a;
                int i15 = h0.a.f14990a;
                a.C0205a.c(activity, intentSender, i10, intent, i11, i12, i13, bundle);
                return;
            }
            a0Var.getClass();
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        throw new IllegalStateException(ag.x.g("Fragment ", fragment, " not attached to Activity"));
    }

    public void supportFinishAfterTransition() {
        int i10 = h0.a.f14990a;
        a.b.a(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    public void supportPostponeEnterTransition() {
        int i10 = h0.a.f14990a;
        a.b.b(this);
    }

    public void supportStartPostponedEnterTransition() {
        int i10 = h0.a.f14990a;
        a.b.e(this);
    }

    public void startActivityFromFragment(@NonNull Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            int i11 = h0.a.f14990a;
            a.C0205a.b(this, intent, -1, bundle);
        } else {
            fragment.r0(intent, i10, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View dispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return dispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : dispatchFragmentsOnCreateView;
    }

    public v(int i10) {
        super(i10);
        this.mFragments = new y(new a());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.t(this);
        this.mStopped = true;
        init();
    }

    @Deprecated
    public void onAttachFragment(@NonNull Fragment fragment) {
    }

    @Override // h0.a.d
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }
}
