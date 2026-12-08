export default function HomePage() {
  return (
    <main className="mx-auto flex min-h-svh max-w-3xl flex-col justify-center px-6">
      <p className="text-sm font-medium tracking-wide text-slate-500">CodeSage</p>
      <h1 className="mt-2 text-4xl font-semibold tracking-tight text-slate-900">
        AI code review for GitHub
      </h1>
      <p className="mt-4 text-lg text-slate-600">
        Phase 1 skeleton. The dashboard for repositories, reviews, and quality
        trends comes after the API can store a review.
      </p>
    </main>
  );
}
