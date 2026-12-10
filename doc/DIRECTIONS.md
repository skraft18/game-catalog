# Portfolio Project Directions

Welcome to the portfolio project directions. Historically, this assignment
was completed in parts. But due to the excessive grading load that the
assignment created, the portfolio project was converted to a single submission.
The individual steps were maintained in this repo for your reference, but the
assignment must be completed as outlined in this document. In other words,
**ignore** any submission instructions you see in the individual docs.

## Assignment Description

In this assignment, you are tasked with creating a software component from
scratch using OSU's discipline as follows:

- Create the kernel and enhanced interfaces as described in the
   [component interfaces docs](03-component-interfaces/03-component-interfaces.md)
- Create the secondary abstract class as described in the
   [component abstract class docs](04-component-abstract-class/04-component-abstract-class.md)
- Create one kernel implementation as described in the
   [component kernel implementation docs](05-component-kernel-implementation/05-component-kernel-implementation.md)

In addition, you must complete the following tasks:

- Write a systematic test suite for all methods in each interface as well as the
  common methods as described in the
  [finishing touches doc](06-component-finishing-touches/06-component-finishing-touches.md)
- Write two qualitatively different use cases for your component as described in the
  [finishing touches doc](06-component-finishing-touches/06-component-finishing-touches.md)

Finally, you may take your component above and beyond expectations by
completing the following tasks:

- Create a CI pipeline that automates your testing on GitHub
- Generate documentation for you component using JavaDoc
- Version your component using your preferred versioning style

## Assignment Rubric

The assignment is graded broadly on the following categories. See Carmen for
the official rubric:

- **Discipline** (30%): how well does the component follow the discipline?
- **Testing** (25%): how systematic are the test cases?
- **Best Practices** (20%): how well-written is the code?
- **Use Cases** (15%): how well do the use cases show off the component?
- **Reflection** (10%): how thoughtful is the writing?

## Assignment Instructions

To complete the assignment, you must do the following **in order**:

1. Review this entire document from top-to-bottom
   - Make sure you have read the rubric and know how you're being assessed
2. Use this repo as a template, as described in the main [README](../README.md)
3. Clone this repo to your machine
4. Create a new branch from `main` and complete all of your work on it
   - `main` must only contain the template files at the time of submission
   - The new branch may be called whatever you like, but `portfolio-project` is
     fine
5. Create your component on your new branch
   - Commit early and often
   - Use descriptive commit messages (e.g., "Add enhanced interfaces")
6. Test your component and include two use cases showing it off
7. Complete the reflection in the next section
8. Create a pull request from your branch to `main`
9. Submit a link of the pull request to Carmen

## Assignment Reflection

Following the completion of the portfolio project, please take some time to
fill out the following reflection prompts. There is no word count, but at least
a few sentences per question would be ideal.

> A common gripe that students express is how much they feel the work they do
> in class fails to map to the real world. Now that you've had a chance to
> complete the portfolio project, how much better (or worse) do you think you
> understand software development and why?

I understand software development a lot more after completing this project. I
especially understand why it matters so much to seperate different aspects of
a big project into different componenets like this one. This project was actually
a huge help for me on a personal project I have been working on recently. I built
GameCatalog to help me with a personal project of turning my old laptop into an
all-in-one retro console. By creating this componenet separatley for this
project, I was able to keep my JavaFX UI code, handling launching Dolphin emulator
, and the nightmare of setting up wii remotes (it is so much worse than you
can imagine). Creating this GameCatalog actually made debugging and working on
my full project much easier.



> Also, did the portfolio project surface any gaps in your own knowledge of
> software development. If so, what are those gaps and how did you address them?

This assignment did surface a few gaps in my knowledge of software development.
One HUGE aspect was planning everything out. At first, I was very lost on where
to start, but after doing some research on how to start something like this
(and asking my dad, who works in industry), I started planning and drawing out
how each part of the component would work together and even how the component
would tie into my personal project overall. Throughout my time at OSU and at my
summer internships at the Cleveland Clinic, I had always been told what to make
and how it should work. Here, I was given absolute freedom, and it was very
daunting at first. I also ran into some small issues, like forgetting that the
components are not in lib by default,
so I had to add those after flooding my screen with red after finishing
the GameCatalogKernel file.

> Finally, as a part of completing the portfolio project, to what extent has
> your perspective of software development changed, if at all? In other words,
> is software development something you still enjoy? If not, why not?

This project made me enjoy the process of software development more as it gave me
a new more structured approach to tackle any other projects in the future. Separating
different aspects into their own components makes it SO much easier to debug. I
am also very happy with the fact I can use this school project on my own personal
project.

> One of the challenges of completing the portfolio project is picking up a lot
> of skills on your own. Some of these skills are, of course, software skills.
> However, there are plenty of other skills you may have picked up through
> this process. Therefore, the first question is what skills did you pick up
> through this process?

I would say the main skill I learned from this project was scoping. Keeping the
component small and not worrying about the UI or Emulator made it a lot simplier
to think about. It also will affect how I work on the rest of my retro console
project as I will try and seperate each different part (UI, Emulation, controllers)
into their own respective workflows

> The follow-up question is: could you rephrase these skills you picked up
> as bullet points that you could put on a resume? Try it below.

-Designed and implemented GameCatalog, a modular Java component built with
separate kernel, enhanced, abstract secondary, and map-backed concrete layers
following Design-by-Contract principles

-Developed a JUnit 4 test suite covering constructors, Standard methods,
kernel and secondary operations, edge cases, and state restoration.

-Built two distinct demos that demonstrate how the component can be used

> Next, how has working on this project affected your career trajectory?
> In other words, do you now hate the topic you picked? Or, are you even more
> interested in it? Both outcomes are valuable to your personal development.

Building this project reinforced my career goals of being a software engineer.
It confirmed that I really do enjoy software development and that I can use it
to create cool things for myself like this retro console.

> Finally, consider the skills you've picked up and your current career
> trajectory. What are some things you could do to continue on your
> career trajectory? Also, who are some mentors you could contact to help
> you stay on your path?

Moving forward, my next step is to connect this component to my actual Java Retro
Game Launcher on my old laptop. I can build separate components to scan for new
ROM folders, and launching the corresponding emulator to its specific game. For
mentors I could reach out you or any of my other CSE professors during my time at
OSU. I could also consult my father as he is interested with progressing my skills

## Assignment Advice

Broadly, this assignment may take anywhere from a few hours to over a full work
week (i.e., 40 hours) to complete depending on the complexity of your design.
Historically, the first part of this assignment was meant to help you scope down
your design, so it is still recommended to complete it even though it is not
graded. You may want to share your ideas with your instructor before you start
coding. In any case, it is your job to budget your time effectively.

With that said, it may not be a good idea to start early. Much of the
discipline will not be exposed to you until the end of week 3. Perhaps a good
starting time would be after your first midterm when you'll know if you need
an exam replacement.

In addition, you will have to learn some of the concepts (e.g., the common
methods) on your own, even though the course will cover them near the end of
the course. So, once you understand how to layer a component (i.e., after week
3), you can begin your work. Do not wait until the end of the course to start.

Also, you may submit the entire component **early** for a chance to get
feedback. There will be an early submission window, about a week before the
second midterm, where you can submit your completed component for an initial
grade. Any submissions after this point will not have a chance to resubmit.

Finally, if you have no idea where to start, consider checking out the
[part 1 docs](01-component-brainstorming/01-component-brainstorming.md).
There, you'll find a link to an article that includes project ideas. It is
recommended to follow the instructions in parts 1 through 6 anyway (even the
proof of concept for your own sanity), but you can continue to ignore the
individual submission instructions since you'll just be submitting everything at
once.

## Artificial Intelligence (AI) Policy

The purpose of this assignment is to help you develop your own skill and style
as a future software developer. You cannot do that if you shortcut your growth
by leveraging the available generative AI tools that exist today (e.g., ChatGPT,
Claude, Gemini, Codex, Copilot, etc.). In fact, even if you plan to entirely
write code in the future by burning tokens, you still need to fundamentally
understand software to step in when things go wrong. Therefore, use of these
tools on this assignment are strictly prohibited.

With that said, it is impossible to prevent you from using "AI" to develop
your component. Copilot is currently embedded in VS Code, and even disabling AI
integration in VS Code using the `chat.disableAIFeatures` is not enough. First,
it's very easy for you to flip the boolean to false or to delete the line
altogether, despite this being an obvious sign of ignoring this disclaimer in
your pull request. Second, there are probably hundreds of chat bot extensions
that bypass this setting. Third, there is really nothing stopping you from
using a third-party tool and dumping the resulting code here. Ultimately,
there is just no way to prove that you used AI.

However, in the same way that educators have no control over the usage of AI,
beyond coding with pen and paper, you have no control over the assessment
process. Therefore, it is in your best interest to do your own work because
only you can trust the work that you produce. If you do not develop the
expertise to do good work, you won't be able to evaluate the output of a chat
bot or agent. You will be putting your grade in the hands of an LLM. Use it at
your own risk.

With that said, since the type of student who will use "AI" on their component
is unlikely to even read this section, a series of prompts are provided in the
AGENTS.md file at the root of the repo. While the most desperate will
certainly find workarounds, hopefully it gives everyone else a good laugh.



