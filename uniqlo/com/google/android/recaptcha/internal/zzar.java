package com.google.android.recaptcha.internal;

import cs.a;
import et.c;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;
import ws.n0;
import ws.o1;
import ws.q;
import ws.s;
import ws.t;
import ws.y0;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzar implements n0 {
    private final /* synthetic */ t zza;

    public zzar(t tVar) {
        this.zza = tVar;
    }

    @Override // ws.o1
    @NotNull
    public final q attachChild(@NotNull s sVar) {
        return this.zza.attachChild(sVar);
    }

    @Override // ws.n0
    public final Object await(@NotNull a aVar) {
        return this.zza.await(aVar);
    }

    @Override // ws.o1
    public final /* synthetic */ void cancel() {
        this.zza.cancel();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, @NotNull Function2 function2) {
        return this.zza.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(@NotNull CoroutineContext.b bVar) {
        return this.zza.get(bVar);
    }

    @Override // ws.o1
    @NotNull
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // ws.o1
    @NotNull
    public final Sequence getChildren() {
        return this.zza.getChildren();
    }

    @Override // ws.n0
    public final Object getCompleted() {
        return this.zza.getCompleted();
    }

    @Override // ws.n0
    public final Throwable getCompletionExceptionOrNull() {
        return this.zza.getCompletionExceptionOrNull();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.b getKey() {
        return this.zza.getKey();
    }

    @Override // ws.n0
    @NotNull
    public final c getOnAwait() {
        return this.zza.getOnAwait();
    }

    @Override // ws.o1
    @NotNull
    public final et.a getOnJoin() {
        return this.zza.getOnJoin();
    }

    @Override // ws.o1
    public final o1 getParent() {
        return this.zza.getParent();
    }

    @Override // ws.o1
    @NotNull
    public final y0 invokeOnCompletion(@NotNull Function1 function1) {
        return this.zza.invokeOnCompletion(function1);
    }

    @Override // ws.o1
    public final boolean isActive() {
        return this.zza.isActive();
    }

    @Override // ws.o1
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // ws.o1
    public final boolean isCompleted() {
        return this.zza.isCompleted();
    }

    @Override // ws.o1
    public final Object join(@NotNull a aVar) {
        return this.zza.join(aVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext minusKey(@NotNull CoroutineContext.b bVar) {
        return this.zza.minusKey(bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return this.zza.plus(coroutineContext);
    }

    @Override // ws.o1
    public final boolean start() {
        return this.zza.start();
    }

    @Override // ws.o1
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    @Override // ws.o1
    @NotNull
    public final y0 invokeOnCompletion(boolean z10, boolean z11, @NotNull Function1 function1) {
        return this.zza.invokeOnCompletion(z10, z11, function1);
    }

    @Override // ws.o1
    @NotNull
    public final o1 plus(@NotNull o1 o1Var) {
        return this.zza.plus(o1Var);
    }

    @Override // ws.o1
    public final /* synthetic */ boolean cancel(Throwable th2) {
        return this.zza.cancel(th2);
    }
}
