# ANVIA INTELLIGENCE — Final Product Specification
Date: 2026-12-27 | Branch: anvia-production-redesign

## Identity and first launch
- App: ANVIA INTELLIGENCE; tagline: Your Entire Phone. One Intelligence.; publisher: POORAV TECHNOLOGIES.
- Application ID: in.pooravtech.anviaintelligence; support: support@pooravtech.in.
- First launch: English, white/light, maximalist Liquid Glass, polished but restrained motion, and reduced-motion support.
- NAROPIC intro: one centered logo, shown once. Use the exact approved supplied asset; no duplicate logo, generated substitute, or text-only approximation. Transition with a short typewriter/opacity reveal.
- Anvia Bits voice sessions show the exact supplied character artwork; animate only with a reliable audio activity signal and preserve the original art.

## Assistant experience
- Chat supports text, voice, image/file attachments, inline image previews, projects, and durable conversation history.
- Web search is on by default only when a configured search backend is reachable. Cite dated sources and links. Never claim social posts/reels were searched unless an authorized source actually returned them.
- Model picker is populated from live, reachable model endpoints. Falcon 5.5 Maximum may be the default only after a real endpoint is configured and health-checked; never fake availability.
- Optimize latency with streaming, cached state, pre-warmed local components, bounded timeouts, cancellation, and native Android APIs. Speed must not bypass security or confirmations.
- Projects retain separate, user-controlled long-term context. Provide inspect/edit/export/delete controls. Never retain passwords, OTPs, payment PINs, or other secrets as memory.

## Voice and screen understanding
- “Hey Anvia” opens/resumes the assistant when the OS grants the required assistant role and the device supports the activation mode. Prefer Android VoiceInteractionService/system assistant role and explicit setup. Offer quick-settings tile, notification action, widget, and headset action as fallbacks; do not promise universal always-on hotword support.
- Support barge-in: new speech interrupts TTS and begins a fresh turn.
- Microphone use remains visible with Android indicators and required foreground notification; provide one-tap pause/stop.
- Screen understanding is opt-in and session-scoped using supported assist-content or Accessibility APIs after clear disclosure. Exclude password/OTP/payment fields and secure windows; do not store screenshots by default.
- Streaming STT/TTS; optional cloud inference with clear network disclosure.

## Actions
- WhatsApp: resolve contacts only with user-approved access; preview recipient and message; send after explicit confirmation. Use supported intents/deep links; do not scrape or automate private UI.
- Calendar/reminders: use Android-supported providers and show a confirmation preview.
- Tatkal: assist with search, availability review, and form preparation through official services. Never request or retain passwords, OTPs, UPI PINs, card PINs, or payment secrets. Final booking/payment stays in the official user-controlled flow; report success only after official confirmation.
- Record an action summary: task, service invoked, approval, and outcome; avoid unrelated data collection.

## Navigation and visual system
- Liquid Glass surfaces, strong contrast, accessible typography, tactile controls, consistent transitions.
- Sidebar primary destinations: Chats, Projects, Upgrade. Settings remains in its dedicated settings area, not sidebar footer.
- Remove external assistant partner marketing from user-facing surfaces; label any provider integrations truthfully in configuration.
- Emojis and images support meaning, with accessible text labels. Respect TalkBack, font scaling, and reduced motion.

## Android / Play release requirements
- Request permissions just-in-time and only for activated features.
- Audit broad package visibility, all-files access, SMS/call-log, background location, exact alarms, and Accessibility against current Play policy; remove permissions not essential to declared core features.
- Provide privacy policy and in-app disclosures for microphone, screen access, contacts, files, web requests, analytics, and memory.
- Implement data safety declarations, applicable account/data deletion, secure token storage, network security, exported-component review, dependency/license review, and release signing.
- Run lint, unit/instrumentation tests, permission-flow tests, accessibility checks, and physical-device testing. Google controls final review; approval cannot be guaranteed.

## Acceptance gates
1. One approved NAROPIC logo; supplied Anvia Bits artwork appears in voice sessions.
2. First launch is English/light/Liquid Glass; reduced-motion honored.
3. Voice setup, activation, interruption, and spoken replies pass on each target device.
4. Screen context is off until enabled; secure fields/windows excluded.
5. WhatsApp recipient/message preview, confirmation, and outcome tested; no credential capture.
6. Search citations are real and linked; no invented social coverage.
7. Project context persists with inspect/edit/export/delete controls.
8. Clean CI, signed APK/AAB, Play policy review, and physical-device acceptance report.

## Status at creation
- CI run #30 succeeded before this spec.
- English locale pin and light first-run fallback were committed.
- Chat drawer now displays ANVIA INTELLIGENCE and the external AI connection entry is removed (commit ea47e7d).
- This is a specification, not proof every feature is implemented or Play-approved.
